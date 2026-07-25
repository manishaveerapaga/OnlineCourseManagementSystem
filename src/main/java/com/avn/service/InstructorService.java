package com.avn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avn.model.Instructor;
import com.avn.repository.InstructorRepository;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    public Instructor addInstructor(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id).orElse(null);
    }

    public Instructor updateInstructor(Long id, Instructor instructor) {

        Instructor existingInstructor = instructorRepository.findById(id).orElse(null);

        if (existingInstructor != null) {

            existingInstructor.setName(instructor.getName());
            existingInstructor.setEmail(instructor.getEmail());
            existingInstructor.setSpecialization(instructor.getSpecialization());

            return instructorRepository.save(existingInstructor);
        }

        return null;
    }

    public void deleteInstructor(Long id) {
        instructorRepository.deleteById(id);
    }

}