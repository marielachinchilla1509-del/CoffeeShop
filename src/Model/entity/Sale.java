/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.entity;

import java.time.LocalDateTime;

/**
 * Represents a sale in the point of sale system.
 * This class stores the date and time when the sale was created
 * and the subtotal amount before taxes are applied.
 *
 * @author hp
 */
public class Sale {

    /** Date and time when the sale was created */
    private LocalDateTime date;

    /** Subtotal amount of the sale */
    private double subTotal;

    /**
     * Creates a new Sale with the current date and time
     * and an initial subtotal value of zero.
     */
    public Sale() {
        this.date = LocalDateTime.now();
        this.subTotal = 0.0;
    }

    /**
     * Returns the date and time of the sale.
     *
     * @return sale date and time
     */
    public LocalDateTime getDate() {
        return date;
    }

    /**
     * Sets the date and time of the sale.
     *
     * @param date date and time to be assigned
     */
    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    /**
     * Returns the subtotal amount of the sale.
     *
     * @return sale subtotal
     */
    public double getSubTotal() {
        return subTotal;
    }

    /**
     * Sets the subtotal amount of the sale.
     *
     * @param subTotal subtotal amount to be assigned
     */
    public void setSubTotal(double subTotal) {
        this.subTotal = subTotal;
    }

    /**
     * Returns a string representation of the sale.
     *
     * @return sale information as a string
     */
    @Override
    public String toString() {
        return "Sale{" + "date=" + date + ", subTotal=" + subTotal + '}';
    }
}