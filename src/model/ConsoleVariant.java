package model;

public class ConsoleVariant {

    private Integer id;
    private Integer brandId;      // Brand ka FK
    private String consoleVariant;
    private String description;

    // ---------- getters & setters ----------
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBrandId() {
        return brandId;
    }

    public void setBrandId(Integer brandId) {
        this.brandId = brandId;
    }

    public String getConsoleVariant() {
        return consoleVariant;
    }

    public void setConsoleVariant(String consoleVariant) {
        this.consoleVariant = consoleVariant;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
