/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Model.entity;

/**
 * Represents a person in the point of sale system.
 * This class contains the basic personal information
 * shared by all types of people in the system.
 *
 * @author hp
 */
public class Person {

    private String id;

    private String name;

    private String phoneNumber;

    /**
     * Creates a new Person with the specified personal information.
     *
     * @param id unique identifier of the person
     * @param name full name of the person
     * @param phoneNumber contact phone number
     */
    public Person(String id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns the person's identifier.
     *
     * @return person's id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the person's identifier.
     *
     * @param id identifier to be assigned
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Returns the person's full name.
     *
     * @return person's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the person's full name.
     *
     * @param name name to be assigned
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the person's phone number.
     *
     * @return person's phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Sets the person's phone number.
     *
     * @param phoneNumber phone number to be assigned
     */
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    /**
     * Returns a string representation of the person.
     *
     * @return person information as a string
     */
    @Override
    public String toString() {
        return "Person{" + "id=" + id + ", name=" + name + ", phoneNumber="
                + phoneNumber + '}';
    }
}