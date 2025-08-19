package com.StudentMarkingSystem.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class MarksheetDto {

    private Long mid;
    private String studentName;
    private Long rollNumber;
    private Long grade;
    private String section;
    private Long maths;
    private Long science;
    private Long english;
    private Long optionalMaths; 
    private Long totalMarks;
    private float gpa;

}
