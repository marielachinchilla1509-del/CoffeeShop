/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package Exceptions;

/**
 * Exception thrown when a person's name does not meet
 * the required validation rules.
 *
 * @author hp
 */
public class InvalidNameException extends IllegalArgumentException {

    /**
     * Creates a new InvalidNameException with a specific message.
     *
     * @param message the detail message explaining the error
     */
    public InvalidNameException(String message) {
        super(message);
    }
}