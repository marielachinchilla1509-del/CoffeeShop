/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package Exceptions;

/**
 * Exception thrown when a phone number is invalid.
 * <p>
 * This exception is used when the phone number does not contain
 * exactly eight numeric digits.
 * </p>
 *
 * @author hp
 */
public class InvalidPhoneNumberException extends IllegalArgumentException {

    /**
     * Creates a new InvalidPhoneNumberException with a specific message.
     *
     * @param message the detail message explaining the error
     */
    public InvalidPhoneNumberException(String message) {
        super(message);
    }
}
