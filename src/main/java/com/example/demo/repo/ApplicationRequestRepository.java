package com.example.demo.repo;

import com.example.demo.com.example.demo.ApplicationRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRequestRepository extends JpaRepository<ApplicationRequest, Long> {

    List<ApplicationRequest> findAllByHandled(boolean handled);
}
