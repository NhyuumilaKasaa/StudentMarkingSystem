package com.StudentMarkingSystem.Model;

import lombok.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToOne;

@Entity
@Table(name="Marksheet")
@Data

public class Marksheet {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="mid", unique=true, nullable = false)
    private Long mid;

    @Column(name="studentName")
    private String studentName;

    @OneToOne
    @JoinColumn(name="rollNumber", referencedColumnName = "rollNumber")
    private StudentDetails rollNumber ;

    @Column(name="grade")
    private Long grade;

    @Column(name="section")
    private String section;

    @Column(name="maths")
    private Long maths;

    @Column(name="science")
    private Long science;

    @Column(name="english")
    private Long english;

    @Column(name="optionalMaths")
    private Long optionalMaths;

    @Column(name="totalMarks")
    private Long totalMarks;

    @Column(name="gpa")
    private float gpa;
}
