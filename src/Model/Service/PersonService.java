/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package Model.Service;

import Exceptions.InvalidIdException;
import Exceptions.InvalidNameException;
import Exceptions.InvalidPhoneNumberException;

/**
 * Provides validation services for data related to a Person.
 * <p>
 * This class centralizes all validation rules associated with
 * personal information such as ID, name, and phone number.
 * </p>
 *
 * @author hp
 */
public class PersonService {

    /**
     * Validates a person's ID.
     * <p>
     * The ID must not be null or empty. The value is entered manually
     * by the user through the console.
     * </p>
     *
     * @param id the personal identifier to validate
     * @throws InvalidIdException if the ID is null or empty
     */
    public static void validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidIdException("ID cannot be empty.");
        }
    }

    /**
     * Validates a person's name.
     * <p>
     * The name must not be null or empty and must contain only
     * letters and spaces.
     * </p>
     *
     * @param name the name to validate
     * @throws InvalidNameException if the name is invalid
     */
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Name cannot be empty.");
        }

        if (!name.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            throw new InvalidNameException(
                "Name can only contain letters and spaces."
            );
        }
    }

    /**
     * Validates a person's phone number.
     * <p>
     * The phone number must contain exactly eight numeric digits,
     * without spaces, hyphens, or other characters.
     * </p>
     *
     * @param phoneNumber the phone number to validate
     * @throws InvalidPhoneNumberException if the phone number is invalid
     */
    public static void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || !phoneNumber.matches("\\d{8}")) {
            throw new InvalidPhoneNumberException(
                "Phone number must contain exactly 8 digits."
            );
        }
    }
}