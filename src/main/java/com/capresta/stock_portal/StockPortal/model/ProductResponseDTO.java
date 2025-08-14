package com.capresta.stock_portal.StockPortal.model;

import org.springframework.stereotype.Component;

@Component
public class ProductResponseDTO {
    private Long id;
    private String productName;
    private String Grounded_Whole;

    private String Master_Pack;
    private double PerUnitWeight ;
    private String location;

    private double MrpPerUnit;

    private String ViewPackageFront; // Base64 string or URL
    private String ViewPackageBack; // base64 encoded image or PDF

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getGrounded_Whole() {
        return Grounded_Whole;
    }

    public void setGrounded_Whole(String grounded_Whole) {
        Grounded_Whole = grounded_Whole;
    }

    public String getMaster_Pack() {
        return Master_Pack;
    }

    public void setMaster_Pack(String master_Pack) {
        Master_Pack = master_Pack;
    }

    public double getPerUnitWeight() {
        return PerUnitWeight;
    }

    public void setPerUnitWeight(double perUnitWeight) {
        PerUnitWeight = perUnitWeight;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public double getMrpPerUnit() {
        return MrpPerUnit;
    }

    public void setMrpPerUnit(double mrpPerUnit) {
        MrpPerUnit = mrpPerUnit;
    }

    public String getViewPackageFront() {
        return ViewPackageFront;
    }

    public void setViewPackageFront(String viewPackageFront) {
        ViewPackageFront = viewPackageFront;
    }

    public String getViewPackageBack() {
        return ViewPackageBack;
    }

    public void setViewPackageBack(String viewPackageBack) {
        ViewPackageBack = viewPackageBack;
    }
}
