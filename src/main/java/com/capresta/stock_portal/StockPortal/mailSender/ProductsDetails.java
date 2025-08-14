package com.capresta.stock_portal.StockPortal.mailSender;

public class ProductsDetails {
    private String productName;
    private String Grounded_Whole;
    private String Master_Pack;
    private String PerUnitWeight;
    private String location;
    private double MrpPerUnit;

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

    public String getPerUnitWeight() {
        return PerUnitWeight;
    }

    public void setPerUnitWeight(String perUnitWeight) {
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
}
