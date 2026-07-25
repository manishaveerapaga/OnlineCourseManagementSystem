package com.avn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avn.dto.EnrollmentDTO;
import com.avn.model.Course;
import com.avn.model.Enrollment;
import com.avn.model.Student;
import com.avn.repository.CourseRepository;
import com.avn.repository.EnrollmentRepository;
import com.avn.repository.StudentRepository;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public Enrollment addEnrollment(EnrollmentDTO dto) {

        Student student = studentRepository.findById(dto.getStudentId()).orElse(null);

        Course course = courseRepository.findById(dto.getCourseId()).orElse(null);

        if (student == null || course == null) {
            throw new RuntimeException("Student or Course not found");
        }

        Enrollment enrollment = new Enrollment();

        enrollment.setStudent(student);
        enrollment.setCourse(course);

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public Enrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id).orElse(null);
    }

    public void deleteEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }
}