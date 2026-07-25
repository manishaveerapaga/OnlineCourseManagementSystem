package com.avn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.avn.model.Course;
import com.avn.service.CourseService;

@RestController
@RequestMapping("/courses")
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Add Course
    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course) {
        return courseService.addCourse(course);
    }

    // Get All Courses
    @GetMapping("/all")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Get Course By Id
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    // Get Course By Name
    @GetMapping("/name/{courseName}")
    public Course getCourseByName(@PathVariable String courseName) {

        Course course = courseService.getCourseByName(courseName);

        if (course == null) {
            throw new RuntimeException("Course Not Found");
        }

        return course;
    }

    // Search Courses
    @GetMapping("/search/{keyword}")
    public List<Course> searchCourses(@PathVariable String keyword) {

        return courseService.searchCourses(keyword);

    }

    // Update Course
    @PutMapping("/update/{id}")
    public Course updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        return courseService.updateCourse(id, course);

    }

    // Delete Course
    @DeleteMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {

        courseService.deleteCourse(id);

        return "Course Deleted Successfully";
    }

}