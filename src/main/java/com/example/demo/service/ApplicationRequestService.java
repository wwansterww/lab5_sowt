package com.example.demo.service;

import com.example.demo.com.example.demo.ApplicationRequest;
import com.example.demo.com.example.demo.Operators;
import com.example.demo.repo.ApplicationRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ApplicationRequestService {
    private final ApplicationRequestRepository repo;

    public ApplicationRequestService(ApplicationRequestRepository repo) {
        this.repo = repo;
    }

    public List<ApplicationRequest> getAllRequests(){ return repo.findAll(); }
    public List<ApplicationRequest> getNewRequests(){ return repo.findAllByHandled(false); }
    public ApplicationRequest getById(Long id){ return repo.findById(id).orElseThrow(); }

    public ApplicationRequest create(ApplicationRequest r){ r.setId(null); r.setHandled(false); return repo.save(r); }

    public void assignOperators(ApplicationRequest r, List<Operators> ops){
        if (r.isHandled()) return;
        r.getOperators().addAll(ops);
        r.setHandled(true);
        repo.save(r);
    }

    public void removeOperator(ApplicationRequest r, Operators op){
        r.getOperators().remove(op);
        repo.save(r);
    }

    public void delete(Long id){ repo.deleteById(id); }
}
