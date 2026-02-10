/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Model.entity;

/**
 * Represents a university student in the point of sale system.
 * This class extends Person and includes academic information
 * used to identify students within the university.
 *
 * @author hp
 */
public class Student extends Person {

    /** Academic career of the student */
    private String career;

    /** University student identifier */
    private String studentID;

    /**
     * Creates a new Student with personal and academic information.
     *
     * @param career academic career of the student
     * @param studentID university student identifier
     * @param id personal identifier
     * @param name student's full name
     * @param phoneNumber student's phone number
     */
    public Student(String career, String studentID, String id, String name,
            String phoneNumber) {
        super(id, name, phoneNumber);
        this.career = career;
        this.studentID = studentID;
    }

    /**
     * Returns the student's academic career.
     *
     * @return student's career
     */
    public String getCareer() {
        return career;
    }

    /**
     * Sets the student's academic career.
     *
     * @param career academic career to be assigned
     */
    public void setCareer(String career) {
        this.career = career;
    }

    /**
     * Returns the student's university identifier.
     *
     * @return student identifier
     */
    public String getStudentID() {
        return studentID;
    }

    /**
     * Sets the student's university identifier.
     *
     * @param studentID student identifier to be assigned
     */
    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    /**
     * Returns a string representation of the student.
     *
     * @return student information as a string
     */
    @Override
    public String toString() {
        return "Student{" + "career=" + career + ", studentID=" + studentID + '}';
    }
}