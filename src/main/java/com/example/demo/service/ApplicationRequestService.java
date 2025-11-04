package com.example.demo.service;

import com.example.demo.com.example.demo.ApplicationRequest;
import com.example.demo.com.example.demo.Operators;
import com.example.demo.repo.ApplicationRequestRepository;
import com.example.demo.repo.OperatorsRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class ApplicationRequestService {

    private final ApplicationRequestRepository requestRepository;
    private final OperatorsRepository operatorsRepository;

    public ApplicationRequestService(ApplicationRequestRepository requestRepository,
                                     OperatorsRepository operatorsRepository) {
        this.requestRepository = requestRepository;
        this.operatorsRepository = operatorsRepository;
    }

    public List<ApplicationRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<ApplicationRequest> findHandled() {
        return requestRepository.findAllByHandled(true);
    }

    public List<ApplicationRequest> findNew() {
        return requestRepository.findAllByHandled(false);
    }

    public ApplicationRequest getById(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    public ApplicationRequest create(ApplicationRequest request) {
        request.setId(null);
        request.setHandled(false);
        return requestRepository.save(request);
    }

    public void markHandled(Long id) {
        ApplicationRequest req = getById(id);
        req.setHandled(true);
        requestRepository.save(req);
    }

    public void assignOperators(Long requestId, List<Long> operatorIds) {
        ApplicationRequest req = getById(requestId);

        List<Operators> ops = operatorsRepository.findAllById(operatorIds);
        Set<Operators> current = req.getOperators();
        if (current == null) {
            current = new HashSet<>();
            req.setOperators(current);
        }
        current.addAll(ops);

        req.setHandled(true);

        requestRepository.save(req);
    }

    public void removeOperators(Long requestId, List<Long> operatorIds) {
        ApplicationRequest req = getById(requestId);
        Set<Operators> current = req.getOperators();
        if (current == null || current.isEmpty()) {
            return;
        }
        List<Operators> toRemove = operatorsRepository.findAllById(operatorIds);
        current.removeAll(toRemove);
        requestRepository.save(req);
    }

    public void delete(Long id) {
        requestRepository.deleteById(id);
    }
}
