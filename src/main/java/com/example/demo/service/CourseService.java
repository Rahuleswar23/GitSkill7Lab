package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public Course addCourse(Course c) {
        return repo.save(c);
    }

    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    public Optional<Course> getCourse(Long id) {
        return repo.findById(id);
    }

    public Course updateCourse(Long id, Course c) {
        return repo.findById(id).map(course -> {
            course.setTitle(c.getTitle());
            course.setDuration(c.getDuration());
            course.setFee(c.getFee());
            return repo.save(course);
        }).orElse(null);
    }

    public boolean deleteCourse(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Course> search(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }
}