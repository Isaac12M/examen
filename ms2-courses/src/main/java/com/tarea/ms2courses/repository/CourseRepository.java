package com.tarea.ms2courses.repository;

import com.tarea.ms2courses.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Page<Course> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<Course> findByInstructorContainingIgnoreCase(String instructor, Pageable pageable);

    Page<Course> findByTitleContainingIgnoreCaseOrInstructorContainingIgnoreCase(String title, String instructor, Pageable pageable);
}