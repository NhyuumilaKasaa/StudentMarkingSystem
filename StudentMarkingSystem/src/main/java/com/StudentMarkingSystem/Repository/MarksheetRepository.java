package com.StudentMarkingSystem.Repository;

import com.StudentMarkingSystem.Model.Marksheet;
import com.StudentMarkingSystem.Model.StudentDetails;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface MarksheetRepository extends JpaRepository<Marksheet,Long> {
    
    Marksheet findByRollNumber(StudentDetails rollNumber);
}
