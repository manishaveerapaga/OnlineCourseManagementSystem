package com.avn.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.avn.model.Assignment;
import com.avn.service.AssignmentService;

@RestController
@RequestMapping("/assignments")
@CrossOrigin(origins = "http://localhost:5173")
public class AssignmentController {

    @Autowired
    private AssignmentService assignmentService;

    // Upload Assignment
    @PostMapping("/upload")
    public Assignment uploadAssignment(@RequestBody Assignment assignment) {
        return assignmentService.uploadAssignment(assignment);
    }

    // View All Assignments
    @GetMapping("/all")
    public List<Assignment> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    // View Assignment By Id
    @GetMapping("/{id}")
    public Assignment getAssignmentById(@PathVariable Long id) {
        return assignmentService.getAssignmentById(id);
    }

    // Delete Assignment
    @DeleteMapping("/delete/{id}")
    public String deleteAssignment(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return "Assignment Deleted Successfully";
    }

    // Download Assignment
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadAssignment(@PathVariable Long id) throws IOException {

        Assignment assignment = assignmentService.getAssignmentById(id);

        if (assignment == null) {
            return ResponseEntity.notFound().build();
        }

        File file = new File(assignment.getFilePath());

        if (!file.exists()) {
            return ResponseEntity.notFound().build();
        }

        ByteArrayResource resource = new ByteArrayResource(Files.readAllBytes(file.toPath()));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + assignment.getFileName() + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(file.length())
                .body(resource);
    }
}