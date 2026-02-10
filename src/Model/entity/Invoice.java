/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.entity;

/**
 * Represents an invoice generated for a sale in the point of sale system.
 * This class stores payment information, total amount, and tax details
 * associated with a completed transaction.
 *
 * @author hp
 */
public class Invoice {

    /** Total amount of the invoice */
    private double total;

    /** Unique invoice number */
    private String invoiceNumber;

    /** Payment method used for the transaction */
    private String paymentMethod;

    /** Tax applied to the invoice */
    private double tax;

    /**
     * Creates a new Invoice with the specified payment and tax information.
     *
     * @param total total amount of the invoice
     * @param invoiceNumber unique invoice identifier
     * @param paymentMethod payment method used
     * @param tax tax applied to the invoice
     */
    public Invoice(double total, String invoiceNumber, String paymentMethod,
            double tax) {
        this.total = total;
        this.invoiceNumber = invoiceNumber;
        this.paymentMethod = paymentMethod;
        this.tax = tax;
    }

    /**
     * Returns the total amount of the invoice.
     *
     * @return invoice total
     */
    public double getTotal() {
        return total;
    }

    /**
     * Sets the total amount of the invoice.
     *
     * @param total total amount to be assigned
     */
    public void setTotal(double total) {
        this.total = total;
    }

    /**
     * Returns the invoice number.
     *
     * @return invoice number
     */
    public String getInvoiceNumber() {
        return invoiceNumber;
    }

    /**
     * Sets the invoice number.
     *
     * @param invoiceNumber invoice identifier to be assigned
     */
    public void setInvoiceNumber(String invoiceNumber) {
        this.invoiceNumber = invoiceNumber;
    }

    /**
     * Returns the payment method used for the invoice.
     *
     * @return payment method
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Sets the payment method for the invoice.
     *
     * @param paymentMethod payment method to be assigned
     */
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    /**
     * Returns the tax applied to the invoice.
     *
     * @return tax amount
     */
    public double getTax() {
        return tax;
    }

    /**
     * Sets the tax applied to the invoice.
     *
     * @param tax tax amount to be assigned
     */
    public void setTax(double tax) {
        this.tax = tax;
    }

    /**
     * Returns a string representation of the invoice.
     *
     * @return invoice information as a string
     */
    @Override
    public String toString() {
        return "Invoice{" + "total=" + total + ", invoiceNumber="
                + invoiceNumber + ", paymentMethod=" + paymentMethod + ", tax="
                + tax + '}';
    }
}