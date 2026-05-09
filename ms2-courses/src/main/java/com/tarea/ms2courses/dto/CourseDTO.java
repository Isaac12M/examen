package com.tarea.ms2courses.dto;

public class CourseDTO {
    private String title;
    private String instructor;
    private Integer durationHours;

    public CourseDTO() {}

    public CourseDTO(String title, String instructor, Integer durationHours) {
        this.title = title;
        this.instructor = instructor;
        this.durationHours = durationHours;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public Integer getDurationHours() { return durationHours; }
    public void setDurationHours(Integer durationHours) { this.durationHours = durationHours; }
}