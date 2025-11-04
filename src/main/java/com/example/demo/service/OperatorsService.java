package com.example.demo.service;

import com.example.demo.com.example.demo.Operators;
import com.example.demo.repo.OperatorsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperatorsService {

    private final OperatorsRepository operatorsRepository;

    public OperatorsService(OperatorsRepository operatorsRepository) {
        this.operatorsRepository = operatorsRepository;
    }

    public List<Operators> findAll() {
        return operatorsRepository.findAll();
    }

    public Operators findById(Long id) {
        return operatorsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operator not found"));
    }
}
