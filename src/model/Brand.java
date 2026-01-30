package model;

public class Brand {

    private Integer id;
    private String brandName;
    private String brandWebsite;
    private String customerCareNo;
    private String customerCareEmail;

    // ---------- getters & setters ----------
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getBrandWebsite() {
        return brandWebsite;
    }

    public void setBrandWebsite(String brandWebsite) {
        this.brandWebsite = brandWebsite;
    }

    public String getCustomerCareNo() {
        return customerCareNo;
    }

    public void setCustomerCareNo(String customerCareNo) {
        this.customerCareNo = customerCareNo;
    }

    public String getCustomerCareEmail() {
        return customerCareEmail;
    }

    public void setCustomerCareEmail(String customerCareEmail) {
        this.customerCareEmail = customerCareEmail;
    }
}
