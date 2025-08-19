package com.StudentMarkingSystem.Service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.StudentMarkingSystem.Model.StudentDetails;
import com.StudentMarkingSystem.Repository.StudentDetailRepository;

import java.util.List;

@Service
public class StudentDetailsService {

    @Autowired
    private StudentDetailRepository studentDetailRepository;

    public StudentDetails getStudentByRollNumber(Long rollNumber) {
        return studentDetailRepository.findByRollNumber(rollNumber);
    }

    public List<StudentDetails> getStudentByGrade(Long grade) {
        return studentDetailRepository.findByGrade(grade);
    }
}
