package com.tarea.ms2courses.service;

import com.tarea.ms2courses.dto.CourseDTO;
import com.tarea.ms2courses.model.Course;
import com.tarea.ms2courses.repository.CourseRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public Page<Course> getAll(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }

    public Optional<Course> getById(Long id) {
        return repo.findById(id);
    }

    public Page<Course> search(String title, String instructor, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        if (title != null && !title.isBlank() && instructor != null && !instructor.isBlank()) {
            return repo.findByTitleContainingIgnoreCaseOrInstructorContainingIgnoreCase(title, instructor, pageable);
        }
        if (title != null && !title.isBlank()) {
            return repo.findByTitleContainingIgnoreCase(title, pageable);
        }
        if (instructor != null && !instructor.isBlank()) {
            return repo.findByInstructorContainingIgnoreCase(instructor, pageable);
        }
        return getAll(page, size);
    }

    public Course create(CourseDTO dto) {
        Course c = new Course(null, dto.getTitle(), dto.getInstructor(), dto.getDurationHours());
        return repo.save(c);
    }

    public Optional<Course> update(Long id, CourseDTO dto) {
        return repo.findById(id).map(c -> {
            c.setTitle(dto.getTitle());
            c.setInstructor(dto.getInstructor());
            c.setDurationHours(dto.getDurationHours());
            return repo.save(c);
        });
    }

    public Optional<Course> partialUpdate(Long id, Map<String, Object> fields) {
        return repo.findById(id).map(c -> {
            if (fields.containsKey("title"))        c.setTitle((String) fields.get("title"));
            if (fields.containsKey("instructor"))  c.setInstructor((String) fields.get("instructor"));
            if (fields.containsKey("durationHours")) c.setDurationHours(Integer.valueOf(fields.get("durationHours").toString()));
            return repo.save(c);
        });
    }

    public boolean delete(Long id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}