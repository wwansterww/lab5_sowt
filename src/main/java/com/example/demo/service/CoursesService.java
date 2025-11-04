package com.example.demo.service;

import com.example.demo.com.example.demo.Courses;
import com.example.demo.repo.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesService {

    private final CoursesRepository coursesRepository;

    public CoursesService(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }

    public List<Courses> findAll() {
        return coursesRepository.findAll();
    }

    public Courses findById(Long id) {
        return coursesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }
}
