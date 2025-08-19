package com.StudentMarkingSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

import com.StudentMarkingSystem.Model.Marksheet;
import com.StudentMarkingSystem.Model.StudentDetails;

import com.StudentMarkingSystem.Repository.StudentDetailRepository;
import com.StudentMarkingSystem.Repository.MarksheetRepository;

import com.StudentMarkingSystem.Service.MarksheetService;

@RestController
public class MarksheetController {

    @Autowired
    private MarksheetRepository marksheetRepository;

    @Autowired
    private StudentDetailRepository studentDetailRepository;
 
    @Autowired
    private MarksheetService marksheetService;

    @PostMapping("/submit-marks")
    public String submitMarks(
    @RequestParam String studentName,
    @RequestParam Long rollNumber,
    @RequestParam Long grade,
    @RequestParam String section,
    @RequestParam Long maths,
    @RequestParam Long science,
    @RequestParam Long english,
    @RequestParam Long optionalMaths
    ){
        Map<String, Object> mark = marksheetService.calculateTotalMarks(maths, science, english, optionalMaths);
        Long totalMarks = (Long) mark.get("totalMarks");
        float gpa = (float) mark.get("gpa");

        StudentDetails student=studentDetailRepository.findByRollNumber(rollNumber);

        Marksheet marksheet = new Marksheet();

        marksheet.setStudentName(studentName);
        marksheet.setRollNumber(student);
        marksheet.setGrade(grade);
        marksheet.setSection(section);
        marksheet.setMaths(maths);
        marksheet.setTotalMarks(totalMarks);
        marksheet.setGpa(gpa);
        marksheet.setScience(science);
        marksheet.setEnglish(english);
        marksheet.setOptionalMaths(optionalMaths);

        marksheetRepository.save(marksheet);

        return "redirect:/submit-marks";
    }

    // Find student by Roll Number.

    @GetMapping("/get-student/{rollNumber}")
    public ResponseEntity<Marksheet> findByRollNumber(@PathVariable Long rollNumber) {
        Marksheet marksheet = marksheetService.findByRollNumber(rollNumber);
        return ResponseEntity.ok(marksheet);
    }

}
