/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.com1321assigment;

/**
 *
 * @author Vunene Mhlanga
 */

public class ReportData {
    private String productCode;
    private String productName;
    private String productCategory;
    private String productWarranty;
    private double productPrice;
    private int productLevel;
    private String productSupplier;

    public ReportData(String code, String name, String category, String warranty, double price, int level, String supplier) {
        productCode = code;
        productName = name;
        productCategory = category;
        productWarranty = warranty;
        productPrice = price;
        productLevel = level;
        productSupplier = supplier;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String code) {
        productCode = code;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String name) {
        productName = name;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String category) {
        productCategory = category;
    }

    public String getProductWarranty() {
        return productWarranty;
    }

    public void setProductWarranty(String warranty) {
        productWarranty = warranty;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double price) {
        productPrice = price;
    }

    public int getProductLevel() {
        return productLevel;
    }

    public void setProductLevel(int level) {
        productLevel = level;
    }

    public String getProductSupplier() {
        return productSupplier;
    }

    public void setProductSupplier(String supplier) {
        productSupplier = supplier;
    }
}
