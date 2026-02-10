/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package Exceptions;

/**
 * Exception thrown when an invalid ID is provided.
 *
 * @author hp
 */
public class InvalidIdException extends IllegalArgumentException {

    /**
     * Creates a new InvalidIdException with a specific message.
     *
     * @param message the detail message explaining the error
     */
    public InvalidIdException(String message) {
        super(message);
    }
}