/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java
 * to edit this template
 */
package Model.Service;

import Model.entity.Customer;
import java.util.Random;

/**
 * Provides services related to Customer creation.
 * <p>
 * This service is intended for non-university customers.
 * A system-generated random identifier is assigned to each customer.
 * </p>
 *
 * @author hp
 */
public class CustomerService {

    /**
     * Creates a new Customer with a system-generated random ID.
     *
     * @param id personal identifier entered by the customer
     * @param name customer's name
     * @param phoneNumber customer's phone number
     * @return a valid Customer object
     */
    public static Customer createCustomer(String id, String name,
            String phoneNumber) {

        // Validate common person data
        PersonService.validateId(id);
        PersonService.validateName(name);
        PersonService.validatePhoneNumber(phoneNumber);

        // Generate random 5-digit ID
        String randomID = generateRandomID();

        return new Customer(randomID, id, name, phoneNumber);
    }

    /**
     * Generates a random 5-digit numeric identifier.
     *
     * @return random customer ID
     */
    private static String generateRandomID() {
        Random random = new Random();
        int number = 10000 + random.nextInt(90000);
        return String.valueOf(number);
    }
}