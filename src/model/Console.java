package model;

import java.util.Date;

public class Console {

    // ---------- FIELDS ----------
    private Integer id;
    private Integer consoleVariantId;   // ✅ YE MISSING THA
    private String consoleNo;
    private String consoleSerialNo;
    private Integer consoleStorageInGb;
    private String oldOrNew;
    private Double purchaseAmount;
    private String jailbreaked;
    private Date purchasedDate;
    private Byte invoiceCopy;

    // ---------- GETTERS & SETTERS ----------

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getConsoleVariantId() {
        return consoleVariantId;
    }

    public void setConsoleVariantId(Integer consoleVariantId) {
        this.consoleVariantId = consoleVariantId;
    }

    public String getConsoleNo() {
        return consoleNo;
    }

    public void setConsoleNo(String consoleNo) {
        this.consoleNo = consoleNo;
    }

    public String getConsoleSerialNo() {
        return consoleSerialNo;
    }

    public void setConsoleSerialNo(String consoleSerialNo) {
        this.consoleSerialNo = consoleSerialNo;
    }

    public Integer getConsoleStorageInGb() {
        return consoleStorageInGb;
    }

    public void setConsoleStorageInGb(Integer consoleStorageInGb) {
        this.consoleStorageInGb = consoleStorageInGb;
    }

    public String getOldOrNew() {
        return oldOrNew;
    }

    public void setOldOrNew(String oldOrNew) {
        this.oldOrNew = oldOrNew;
    }

    public Double getPurchaseAmount() {
        return purchaseAmount;
    }

    public void setPurchaseAmount(Double purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    public String getJailbreaked() {
        return jailbreaked;
    }

    public void setJailbreaked(String jailbreaked) {
        this.jailbreaked = jailbreaked;
    }

    public Date getPurchasedDate() {
        return purchasedDate;
    }

    public void setPurchasedDate(Date purchasedDate) {
        this.purchasedDate = purchasedDate;
    }

    public Byte getInvoiceCopy() {
        return invoiceCopy;
    }

    public void setInvoiceCopy(Byte invoiceCopy) {
        this.invoiceCopy = invoiceCopy;
    }
}
