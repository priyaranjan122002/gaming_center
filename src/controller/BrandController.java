package controller;

import dao.BrandDAO;
import model.Brand;

public class BrandController {

    private BrandDAO dao;

    // Constructor
    public BrandController() {
        dao = new BrandDAO();
    }

    // Save Brand
    public void saveBrand(Brand brand) {
        dao.save(brand);
    }
}
