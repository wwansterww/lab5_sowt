package com.example.demo.service;

import com.example.demo.com.example.demo.Operators;
import com.example.demo.repo.OperatorsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperatorsService {
    private final OperatorsRepository repo;

    public OperatorsService(OperatorsRepository repo) { this.repo = repo; }

    public List<Operators> getAll(){ return repo.findAll(); }
    public Operators getById(Long id){ return repo.findById(id).orElseThrow(); }
}
