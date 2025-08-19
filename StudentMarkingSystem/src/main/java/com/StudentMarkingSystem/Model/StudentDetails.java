package com.StudentMarkingSystem.Model;

import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;

@Entity
@Table(name="StudentDetails")
@Data

public class StudentDetails {

    @Column(name="studentName")
    private String studentName;

    @Id
    @Column(name="rollNumber", unique=true, nullable = false)
    private Long rollNumber;

    @Column(name="grade")
    private Long grade;

    @Column(name="section")
    private String section;

    @Column(name="bloodGroup")
    private String bloodGroup;

    @Column(name="contactNumber", length=15)
    private String contactNumber;

    @Column(name="email")
    private String email;

}
