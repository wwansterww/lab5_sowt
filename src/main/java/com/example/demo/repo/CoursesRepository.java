package com.example.demo.repo;

import com.example.demo.com.example.demo.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursesRepository extends JpaRepository<Courses, Long> {
}
