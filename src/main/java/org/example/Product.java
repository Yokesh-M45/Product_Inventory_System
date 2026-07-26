package org.example;

public class Product {

    private int productId;
    private String productName;
    private String categoryBrand;
    private double price;
    private int stockQuantity;
    private String supplierName;

    public Product(int productId, String productName, String categoryBrand, double price, int stockQuantity, String supplierName) {
        this.productId = productId;
        this.productName = productName;
        this.categoryBrand = categoryBrand;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.supplierName = supplierName;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategoryBrand() {
        return categoryBrand;
    }

    public void setCategoryBrand(String categoryBrand) {
        this.categoryBrand = categoryBrand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
    @Override
    public String toString(){
        return "Product Details : { Product Id: "+productId+" Product Name: "+productName+" Category Brand: "+categoryBrand+" Price: "+price+" Stock Quantity: "+stockQuantity+" Supplier Name: "+supplierName+"}";
    }
}
