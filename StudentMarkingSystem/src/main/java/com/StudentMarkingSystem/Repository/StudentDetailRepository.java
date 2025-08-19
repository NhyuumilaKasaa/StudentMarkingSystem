package com.StudentMarkingSystem.Repository;

import java.util.List;

import com.StudentMarkingSystem.Model.StudentDetails;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentDetailRepository extends JpaRepository<StudentDetails,Long> {
    StudentDetails findByRollNumber(Long rollNumber);

    List<StudentDetails> findByGrade(Long grade);
}
