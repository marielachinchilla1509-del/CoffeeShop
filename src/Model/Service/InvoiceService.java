/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package Model.Service;

import Model.entity.Invoice;
import java.util.UUID;

/**
 * Provides services related to invoice creation and calculation.
 * <p>
 * This service is responsible for calculating tax, total amount,
 * validating payment information, and generating invoice numbers.
 * </p>
 *
 * <p>
 * <b>Design note:</b> This class avoids the use of magic numbers by
 * defining constant values with descriptive names.
 * </p>
 *
 * @author hp
 */
public class InvoiceService {

    /**
     * Tax rate applied to all invoices.
     * This constant prevents the use of magic numbers.
     */
    public static final double TAX_RATE = 0.13;

    /**
     * Creates a new Invoice based on the sale subtotal and payment method.
     *
     * @param subTotal subtotal amount of the sale
     * @param paymentMethod payment method used for the invoice
     * @return a fully calculated Invoice object
     */
    public static Invoice createInvoice(double subTotal,
            String paymentMethod) {

        validateSubTotal(subTotal);
        validatePaymentMethod(paymentMethod);

        double tax = calculateTax(subTotal);
        double total = subTotal + tax;
        String invoiceNumber = generateInvoiceNumber();

        return new Invoice(total, invoiceNumber, paymentMethod, tax);
    }

    /**
     * Calculates the tax amount based on the subtotal.
     *
     * @param subTotal subtotal of the sale
     * @return calculated tax
     */
    private static double calculateTax(double subTotal) {
        return subTotal * TAX_RATE;
    }

    /**
     * Generates a unique invoice number.
     *
     * @return invoice number
     */
    private static String generateInvoiceNumber() {
        return UUID.randomUUID().toString()
                .substring(0, 8)
                .toUpperCase();
    }

    /**
     * Validates the payment method.
     *
     * @param paymentMethod payment method to validate
     */
    private static void validatePaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Payment method cannot be empty."
            );
        }
    }

    /**
     * Validates the subtotal amount.
     *
     * @param subTotal subtotal to validate
     */
    private static void validateSubTotal(double subTotal) {
        if (subTotal <= 0) {
            throw new IllegalArgumentException(
                "Subtotal must be greater than zero."
            );
        }
    }
}