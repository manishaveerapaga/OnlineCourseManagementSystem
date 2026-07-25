package com.avn.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.avn.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    // Exact Name
    Optional<Course> findByCourseName(String courseName);

    // Search
    List<Course> findByCourseNameContainingIgnoreCase(String keyword);

}