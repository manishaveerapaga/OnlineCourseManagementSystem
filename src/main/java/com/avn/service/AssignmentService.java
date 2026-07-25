package com.avn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avn.model.Assignment;
import com.avn.repository.AssignmentRepository;

@Service
public class AssignmentService {

    @Autowired
    private AssignmentRepository assignmentRepository;

    // Upload Assignment
    public Assignment uploadAssignment(Assignment assignment) {
        return assignmentRepository.save(assignment);
    }

    // View All Assignments
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    // View Assignment By Id
    public Assignment getAssignmentById(Long id) {
        return assignmentRepository.findById(id).orElse(null);
    }

    // Delete Assignment
    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }
}