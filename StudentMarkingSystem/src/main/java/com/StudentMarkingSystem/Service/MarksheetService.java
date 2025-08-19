package com.StudentMarkingSystem.Service;

import com.StudentMarkingSystem.Model.StudentDetails;
import com.StudentMarkingSystem.Repository.StudentDetailRepository;

import com.StudentMarkingSystem.Model.Marksheet;
import com.StudentMarkingSystem.Repository.MarksheetRepository;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

@Service
public class MarksheetService {

    @Autowired
    private MarksheetRepository marksheetRepository;

    @Autowired
    private StudentDetailRepository studentDetailRepository;

    public Map<String, Object> calculateTotalMarks(
        Long maths,
        Long science,
        Long english,
        Long optionalMaths
    ) {
        Long totalMarks = maths + science + english + optionalMaths;
        float forGpa = (totalMarks / 400.0f) * 100;

        float Gpa;
        if (forGpa > 90 && forGpa <= 100) {
            Gpa = 4.0f;
        } else if (forGpa > 80 && forGpa <= 90) {
            Gpa = 3.60f;
        } else if (forGpa > 70 && forGpa <= 80) {
            Gpa = 3.20f;
        } else if (forGpa > 60 && forGpa <= 70) {
            Gpa = 2.80f;
        } else if (forGpa > 50 && forGpa <= 60) {
            Gpa = 2.40f;
        } else if (forGpa > 40 && forGpa <= 50) {
            Gpa = 2.00f;
        } else if (forGpa > 30 && forGpa <= 40) {
            Gpa = 1.60f;
        } else if (forGpa > 20 && forGpa <= 30) {
            Gpa = 1.20f;
        } else {
            Gpa = 0.80f;
        }

        Map<String, Object> result = new HashMap<>();
        result.put("totalMarks", totalMarks);
        result.put("gpa", Gpa);
        
        return result;
    }

    // Find Marksheet by Roll Number.

    public Marksheet findByRollNumber(Long rollNumber) {
        StudentDetails student = studentDetailRepository.findByRollNumber(rollNumber);
        return marksheetRepository.findByRollNumber(student);
    }
}

