package view;

import dao.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Timer;
import java.util.TimerTask;

public class DashboardUI extends JFrame {

    private JLabel lblPayment;
    private int selectedStation = 0;
    private double selectedAmount = 0;

    public DashboardUI() {

        setTitle("Gaming Center Dashboard");
        setSize(1200, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(10,10,20));

        // ================= TOP BAR =================
        JLabel title = new JLabel("", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(25,25,45));
        title.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        add(title, BorderLayout.NORTH);

        new javax.swing.Timer(1000, e -> {
            String now = new java.text.SimpleDateFormat("dd MMM yyyy  hh:mm:ss a")
                    .format(new java.util.Date());
            title.setText("🎮 GAMING DASHBOARD  |  " + now);
        }).start();

        // ================= LEFT MENU =================
        JPanel leftMenu = new JPanel(new GridLayout(6,1,10,10));
        leftMenu.setBackground(new Color(30,30,50));
        leftMenu.setPreferredSize(new Dimension(200,0));
        leftMenu.setBorder(BorderFactory.createEmptyBorder(20,10,20,10));

        leftMenu.add(menuBtn("Brand", () -> new BrandUI()));
        leftMenu.add(menuBtn("Console Variant", () -> new ConsoleVariantUI()));
        leftMenu.add(menuBtn("Console", () -> new ConsoleUI()));
        leftMenu.add(menuBtn("Display", () -> new DisplayUI()));
        leftMenu.add(menuBtn("Controller", () -> new ControllerUI()));
        leftMenu.add(menuBtn("Station", () -> new StationUI()));

        add(leftMenu, BorderLayout.WEST);

        // ================= CENTER PANEL =================
        JPanel mainPanel = new JPanel(new GridLayout(0,2,20,20));
        mainPanel.setBackground(new Color(10,10,20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        loadStations(mainPanel);
        add(new JScrollPane(mainPanel), BorderLayout.CENTER);

        // ================= PAYMENT PANEL =================
        JPanel paymentPanel = new JPanel(new BorderLayout());
        paymentPanel.setBackground(new Color(150,40,40));
        paymentPanel.setPreferredSize(new Dimension(100,60));

        lblPayment = new JLabel("   Select Station for Billing");
        lblPayment.setForeground(Color.WHITE);
        lblPayment.setFont(new Font("Segoe UI",Font.BOLD,16));

        JButton btnCollect = new JButton("Collect Payment");
        btnCollect.setFont(new Font("Segoe UI",Font.BOLD,14));
        btnCollect.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Payment Collected for Station " + selectedStation +
                            "\nAmount: ₹" + String.format("%.2f", selectedAmount));
            lblPayment.setText("   Payment Completed");
        });

        paymentPanel.add(lblPayment,BorderLayout.WEST);
        paymentPanel.add(btnCollect,BorderLayout.EAST);
        add(paymentPanel,BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= LOAD STATIONS =================
    private void loadStations(JPanel mainPanel){

        try(Connection c = DBConnection.getConnection();
            Statement s = c.createStatement();
            ResultSet rs = s.executeQuery(
                    "SELECT s.id AS stationId, s.status, s.per_minute_rate, " +
                            "c.console_no, d.display_size, d.refresh_rate, ps.start_time " +
                            "FROM station s " +
                            "LEFT JOIN console c ON s.console_id = c.id " +
                            "LEFT JOIN display d ON s.display_id = d.id " +
                            "LEFT JOIN play_session ps ON s.id = ps.station_id AND ps.status='ACTIVE'"
            )){

            while(rs.next()){
                mainPanel.add(createStationPanel(rs));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // ================= STATION PANEL =================
    private JPanel createStationPanel(ResultSet rs) throws Exception{

        int stationId = rs.getInt("stationId");
        String status = rs.getString("status");
        if(status == null) status = "IDLE";

        double rate = rs.getDouble("per_minute_rate");

        Timestamp ts = rs.getTimestamp("start_time");
        LocalDateTime startTime = (ts != null) ? ts.toLocalDateTime() : null;

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel,BoxLayout.Y_AXIS));
        panel.setBackground(new Color(40,40,60));
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.CYAN,2),
                "STATION "+stationId,
                0,0,new Font("Segoe UI",Font.BOLD,14),Color.CYAN
        ));

        JLabel lblStatus = neonLabel("Status: "+status);
        JLabel lblTime = neonLabel("Time: 0 sec");
        JLabel lblAmount = neonLabel("Amount: Rs 0");

        JButton btn = new JButton(status.equals("ACTIVE")?"STOP":"START");
        styleButton(btn,status.equals("ACTIVE"));

        final Timer[] timer = new Timer[1];

        if(status.equals("ACTIVE") && startTime!=null){
            timer[0] = new Timer();
            startLiveTimer(timer[0],startTime,rate,lblTime,lblAmount,stationId);
        }

        btn.addActionListener(e->{
            if(btn.getText().equals("START")){
                startPlay(stationId);
                btn.setText("STOP");
                lblStatus.setText("Status: ACTIVE");
                styleButton(btn,true);

                timer[0] = new Timer();
                startLiveTimer(timer[0],LocalDateTime.now(),rate,lblTime,lblAmount,stationId);

            }else{
                stopPlay(stationId,rate);
                btn.setText("START");
                lblStatus.setText("Status: IDLE");
                styleButton(btn,false);

                if(timer[0]!=null) timer[0].cancel();
                lblTime.setText("Time: 0 sec");
                lblAmount.setText("Amount: Rs 0");
            }
        });

        panel.add(neonLabel("Console: "+rs.getString("console_no")));
        panel.add(neonLabel("Display: "+rs.getInt("display_size")+"\" | "+rs.getInt("refresh_rate")+"Hz"));
        panel.add(neonLabel("Rate: Rs "+rate+"/min"));
        panel.add(lblStatus);
        panel.add(lblTime);
        panel.add(lblAmount);
        panel.add(Box.createVerticalStrut(8));
        panel.add(btn);

        return panel;
    }

    // ================= LIVE TIMER =================
    private void startLiveTimer(Timer timer, LocalDateTime startTime,
                                double rate, JLabel lblTime, JLabel lblAmount,
                                int stationId){

        timer.scheduleAtFixedRate(new TimerTask(){
            public void run(){
                long sec = Duration.between(startTime,LocalDateTime.now()).getSeconds();
                long min = sec / 60;
                long remSec = sec % 60;

                double amt = (sec / 60.0) * rate;

                selectedStation = stationId;
                selectedAmount = amt;

                SwingUtilities.invokeLater(()->{
                    lblTime.setText("Time: "+min+" min "+remSec+" sec");
                    lblAmount.setText("Amount: Rs "+String.format("%.2f",amt));
                    lblPayment.setText("   Station "+stationId+" → ₹"+String.format("%.2f",amt));
                });
            }
        },0,1000);
    }

    private JLabel neonLabel(String text){
        JLabel l = new JLabel(text);
        l.setForeground(Color.WHITE);
        l.setFont(new Font("Segoe UI",Font.BOLD,14));
        return l;
    }

    private void styleButton(JButton btn,boolean active){
        btn.setFont(new Font("Segoe UI",Font.BOLD,14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(active?new Color(200,40,40):new Color(40,180,99));
    }

    private JButton menuBtn(String text,Runnable action){
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI",Font.BOLD,16));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(70,70,120));
        b.setBorder(BorderFactory.createLineBorder(Color.WHITE,1));
        b.addActionListener(e->action.run());
        return b;
    }

    private void startPlay(int id){
        try(Connection c = DBConnection.getConnection()){
            c.createStatement().executeUpdate(
                    "INSERT INTO play_session(station_id,start_time,status) VALUES("+id+",NOW(),'ACTIVE')");
            c.createStatement().executeUpdate(
                    "UPDATE station SET status='ACTIVE' WHERE id="+id);
        }catch(Exception e){ e.printStackTrace(); }
    }

    private void stopPlay(int id,double rate){
        try(Connection c = DBConnection.getConnection()){
            PreparedStatement ps = c.prepareStatement(
                    "UPDATE play_session SET end_time=NOW()," +
                            "total_minutes=TIMESTAMPDIFF(MINUTE,start_time,NOW())," +
                            "amount=TIMESTAMPDIFF(MINUTE,start_time,NOW())*?," +
                            "status='STOPPED' WHERE station_id=? AND status='ACTIVE'");
            ps.setDouble(1,rate);
            ps.setInt(2,id);
            ps.executeUpdate();

            c.createStatement().executeUpdate(
                    "UPDATE station SET status='IDLE' WHERE id="+id);
        }catch(Exception e){ e.printStackTrace(); }
    }
}
