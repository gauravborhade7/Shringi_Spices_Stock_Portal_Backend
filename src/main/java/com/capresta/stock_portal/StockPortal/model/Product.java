package com.capresta.stock_portal.StockPortal.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Component
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Column(name = "Grounded/Whole")
    private String Grounded_Whole;

    @Column(name = "Master Pack")
    private String Master_Pack;


    @Column(name = "Per_Unit_Weight")
    private String PerUnitWeight;

    @Column(name = "location")
    private String location;

    @Column(name = "MRP_Per_Unit")
    private double MrpPerUnit;



@Column(name = "View_Package_Front")
private String ViewPackageFront;


@Column(name = "View_Package_Back")
private String ViewPackageBack;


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

