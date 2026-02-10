package Model.entity;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Represents a product available in the point of sale system.
 * This class stores information related to product availability,
 * pricing, stock, and classification.
 *
 * @author hp
 */
public class Product {
    
    /** Indicates whether the product is active or available for sale */
    private boolean productStatus;

    /** Price of the product */
    private double price;

    /** Available stock quantity */
    private int stock;

    /** Category to which the product belongs */
    private String category;

    /** Unique product code */
    private String code;

    /** Name of the product */
    private String productName;

    /**
     * Creates a new Product with the specified information.
     *
     * @param productStatus availability status of the product
     * @param price price of the product
     * @param stock available stock quantity
     * @param category product category
     * @param code unique product code
     * @param productName name of the product
     */
    public Product(boolean productStatus, double price, int stock,
            String category, String code, String productName) {
        this.productStatus = productStatus;
        this.price = price;
        this.stock = stock;
        this.category = category;
        this.code = code;
        this.productName = productName;
    }

    /**
     * Indicates whether the product is available for sale.
     *
     * @return true if the product is active, false otherwise
     */
    public boolean isProductStatus() {
        return productStatus;
    }

    /**
     * Sets the availability status of the product.
     *
     * @param productStatus availability status to be assigned
     */
    public void setProductStatus(boolean productStatus) {
        this.productStatus = productStatus;
    }

    /**
     * Returns the price of the product.
     *
     * @return product price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the product.
     *
     * @param price price to be assigned
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Returns the available stock quantity.
     *
     * @return stock quantity
     */
    public int getStock() {
        return stock;
    }

    /**
     * Sets the available stock quantity.
     *
     * @param stock stock quantity to be assigned
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * Returns the category of the product.
     *
     * @return product category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the category of the product.
     *
     * @param category product category to be assigned
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Returns the product code.
     *
     * @return product code
     */
    public String getCode() {
        return code;
    }

    /**
     * Sets the product code.
     *
     * @param code product code to be assigned
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * Returns the product name.
     *
     * @return product name
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the product name.
     *
     * @param productName product name to be assigned
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }

    /**
     * Returns a string representation of the product.
     *
     * @return product information as a string
     */
    @Override
    public String toString() {
        return "Product{" + "productStatus=" + productStatus + ", price="
                + price + ", stock=" + stock + ", category=" + category
                + ", code=" + code + ", productName=" + productName + '}';
    }
}