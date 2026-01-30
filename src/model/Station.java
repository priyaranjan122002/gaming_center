package model;

public class Station {

    private Integer id;
    private Integer stationCapacity;
    private Integer consoleId;
    private Double perHourRate;
    private Double perMinuteRate;
    private String status;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getStationCapacity() {
        return stationCapacity;
    }

    public void setStationCapacity(Integer stationCapacity) {
        this.stationCapacity = stationCapacity;
    }

    public Integer getConsoleId() {
        return consoleId;
    }

    public void setConsoleId(Integer consoleId) {
        this.consoleId = consoleId;
    }

    public Double getPerHourRate() {
        return perHourRate;
    }

    public void setPerHourRate(Double perHourRate) {
        this.perHourRate = perHourRate;
    }

    public Double getPerMinuteRate() {
        return perMinuteRate;
    }

    public void setPerMinuteRate(Double perMinuteRate) {
        this.perMinuteRate = perMinuteRate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
