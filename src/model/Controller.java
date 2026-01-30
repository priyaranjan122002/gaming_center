package model;

public class Controller {

    private Integer id;
    private String controllerName;
    private String serialNo;
    private String controllerNo;
    private String seperatelyPurchased; // Yes / No
    private Double purchaseAmount;
    private Integer brandId;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getControllerName() { return controllerName; }
    public void setControllerName(String controllerName) { this.controllerName = controllerName; }

    public String getSerialNo() { return serialNo; }
    public void setSerialNo(String serialNo) { this.serialNo = serialNo; }

    public String getControllerNo() { return controllerNo; }
    public void setControllerNo(String controllerNo) { this.controllerNo = controllerNo; }

    public String getSeperatelyPurchased() { return seperatelyPurchased; }
    public void setSeperatelyPurchased(String seperatelyPurchased) {
        this.seperatelyPurchased = seperatelyPurchased;
    }

    public Double getPurchaseAmount() { return purchaseAmount; }
    public void setPurchaseAmount(Double purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }

    public Integer getBrandId() { return brandId; }
    public void setBrandId(Integer brandId) { this.brandId = brandId; }
}
