package com.StudentMarkingSystem.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/submit-marks")
    public String submitMarks() {
        return "marks";
    }

    @GetMapping("/submit-student-details")
    public String submitStudentDetails() {
        return "student_details";
    }

    @GetMapping("/submit-entry")
    public String submitEntry() {
        return "entry";
    }
}
