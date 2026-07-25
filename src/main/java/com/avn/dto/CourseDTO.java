package com.avn.dto;

public class CourseDTO {

    private String courseName;
    private String description;
    private String duration;
    private Double fee;
    private String instructor;

    public CourseDTO() {
    }

    public CourseDTO(String courseName, String description, String duration,
                     Double fee, String instructor) {
        this.courseName = courseName;
        this.description = description;
        this.duration = duration;
        this.fee = fee;
        this.instructor = instructor;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public Double getFee() {
        return fee;
    }

    public void setFee(Double fee) {
        this.fee = fee;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
}