package com.klu.autowire.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id;
    private String name;
    private String gender;

    // Autowired object
    @Autowired
    private Certification certification;

    public Student() {
        this.id = 101;
        this.name = "Gayatri";
        this.gender = "Female";
    }

    public void displayStudent() {

        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Gender       : " + gender);

        System.out.println("\nCertification Details:");
        certification.displayCertification();
    }
}