/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.entity;

/**
 * Represents a teacher in the point of sale system.
 * This class extends Person and is used to identify
 * university teachers who make purchases in the system.
 *
 * @author hp
 */
public class Teacher extends Person {

    /** University teacher identifier */
    private String teacherID;

    /**
     * Creates a new Teacher with personal information and
     * a university teacher identifier.
     *
     * @param teacherID university teacher identifier
     * @param id personal identifier
     * @param name teacher's full name
     * @param phoneNumber teacher's phone number
     */
    public Teacher(String teacherID, String id, String name, String phoneNumber) {
        super(id, name, phoneNumber);
        this.teacherID = teacherID;
    }

    /**
     * Returns the teacher's university identifier.
     *
     * @return teacher identifier
     */
    public String getTeacherID() {
        return teacherID;
    }

    /**
     * Sets the teacher's university identifier.
     *
     * @param teacherID teacher identifier to be assigned
     */
    public void setTeacherID(String teacherID) {
        this.teacherID = teacherID;
    }

    /**
     * Returns a string representation of the teacher.
     *
     * @return teacher information as a string
     */
    @Override
    public String toString() {
        return "Teacher{" + "teacherID=" + teacherID + '}';
    }
}