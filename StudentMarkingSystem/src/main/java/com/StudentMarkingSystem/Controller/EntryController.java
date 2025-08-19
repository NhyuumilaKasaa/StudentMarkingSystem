package com.StudentMarkingSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.StudentMarkingSystem.Model.Marksheet;
import com.StudentMarkingSystem.Model.StudentDetails;
import com.StudentMarkingSystem.Repository.StudentDetailRepository;
import com.StudentMarkingSystem.Repository.MarksheetRepository;

import org.springframework.ui.Model;

@RestController
public class EntryController {

    @Autowired
    private StudentDetailRepository studentDetailRepository;

    @Autowired
    private MarksheetRepository marksheetRepository;

    @GetMapping("/result")
    public String showOutput(@RequestParam Long rollNumber, Model model) {

       StudentDetails student = studentDetailRepository.findByRollNumber(rollNumber);
       Marksheet m = marksheetRepository.findByRollNumber(student);

        model.addAttribute("studentName", m.getStudentName());
        model.addAttribute("grade", m.getGrade());
        model.addAttribute("section", m.getSection());
        model.addAttribute("totalMarks", m.getTotalMarks());
        model.addAttribute("gpa", m.getGpa());

        return "entry"; // This will render entry.html
    }
}
