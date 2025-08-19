package com.StudentMarkingSystem.DTO;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class StudentDetailsDto {

   private String studentName; 
   private int rollNumber; 
   private int grade; 
   private String section; 
   private String bloodGroup;
   private String contactNumber; 
   private String email;   
}
