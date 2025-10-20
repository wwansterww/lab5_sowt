package com.example.demo.service;

import com.example.demo.com.example.demo.Courses;
import com.example.demo.repo.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesService {
    private final CoursesRepository repo;

    public CoursesService(CoursesRepository repo) { this.repo = repo; }

    public List<Courses> getAllCourses() { return repo.findAll(); }
    public Courses getById(Long id){ return repo.findById(id).orElseThrow(); }
}
