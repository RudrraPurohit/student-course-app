package com.rudra.studentcourseapp;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    // 🔥 ADD THIS (relationship)
    @ManyToOne
    private Course course;

    // Default constructor (important)
    public Student() {}

    // Constructor WITHOUT id (BEST PRACTICE)
    public Student(String name, Course course) {
        this.name = name;
        this.course = course;
    }

    // Constructor WITH id (optional)
    public Student(int id, String name, Course course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}