package model;

public class Display {

    private Integer id;
    private Integer brandId;
    private Integer displaySize;
    private Integer resolutionA;
    private Integer resolutionB;
    private Integer refreshRate;
    private String category;  // TV / Gaming Monitor
    private String oldOrNew;  // Old / New
    private Double purchaseAmount;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Integer getBrandId() { return brandId; }
    public void setBrandId(Integer brandId) { this.brandId = brandId; }

    public Integer getDisplaySize() { return displaySize; }
    public void setDisplaySize(Integer displaySize) { this.displaySize = displaySize; }

    public Integer getResolutionA() { return resolutionA; }
    public void setResolutionA(Integer resolutionA) { this.resolutionA = resolutionA; }

    public Integer getResolutionB() { return resolutionB; }
    public void setResolutionB(Integer resolutionB) { this.resolutionB = resolutionB; }

    public Integer getRefreshRate() { return refreshRate; }
    public void setRefreshRate(Integer refreshRate) { this.refreshRate = refreshRate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getOldOrNew() { return oldOrNew; }
    public void setOldOrNew(String oldOrNew) { this.oldOrNew = oldOrNew; }

    public Double getPurchaseAmount() { return purchaseAmount; }
    public void setPurchaseAmount(Double purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
    }
}
