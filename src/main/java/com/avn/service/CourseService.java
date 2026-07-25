package com.avn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avn.model.Course;
import com.avn.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    // Add Course
    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Get Course By Id
    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    // Get Course By Name
    public Course getCourseByName(String courseName) {
        return courseRepository.findByCourseName(courseName).orElse(null);
    }

    // Search Courses
    public List<Course> searchCourses(String keyword) {

        return courseRepository.findByCourseNameContainingIgnoreCase(keyword);

    }

    // Update Course
    public Course updateCourse(Long id, Course course) {

        Course existingCourse = courseRepository.findById(id).orElse(null);

        if (existingCourse != null) {

            existingCourse.setCourseName(course.getCourseName());
            existingCourse.setDescription(course.getDescription());
            existingCourse.setDuration(course.getDuration());
            existingCourse.setFee(course.getFee());
            existingCourse.setInstructor(course.getInstructor());

            return courseRepository.save(existingCourse);
        }

        return null;
    }

    // Delete Course
    public void deleteCourse(Long id) {

        courseRepository.deleteById(id);

    }

}