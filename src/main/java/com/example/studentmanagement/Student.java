package com.example.studentmanagement;

public class Student {

    private String name;
    private String rollNumber;
    private String grade;

    // Constructor
    public Student(String name, String rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    // Getters
    public String getName()       { return name; }
    public String getRollNumber() { return rollNumber; }
    public String getGrade()      { return grade; }

    // Setters
    public void setName(String name)             { this.name = name; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public void setGrade(String grade)           { this.grade = grade; }
}
