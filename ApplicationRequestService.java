package com.example.lab500.service;

import com.example.lab500.model.ApplicationRequest;
import com.example.lab500.model.Operator;
import com.example.lab500.repository.ApplicationRequestRepository;
import com.example.lab500.repository.OperatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ApplicationRequestService {

    private final ApplicationRequestRepository repository;
    private final OperatorRepository operatorRepository;

    @Autowired
    public ApplicationRequestService(ApplicationRequestRepository repository,
                                     OperatorRepository operatorRepository) {
        this.repository = repository;
        this.operatorRepository = operatorRepository;
    }

    // --- стандартные методы для заявок ---
    public List<ApplicationRequest> getAllRequests() {
        return repository.findAll();
    }

    public List<ApplicationRequest> getPendingRequests() {
        return repository.findByHandled(false);
    }

    public List<ApplicationRequest> getHandledRequests() {
        return repository.findByHandled(true);
    }

    public ApplicationRequest getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ApplicationRequest save(ApplicationRequest request) {
        return repository.save(request);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public void markAsHandled(Long id) {
        ApplicationRequest request = repository.findById(id).orElseThrow();
        request.setHandled(true);
        repository.save(request);
    }

    // --- ⚙️ ДОБАВЬ ЭТО: методы для операторов ---
    public List<Operator> getAllOperators() {
        return operatorRepository.findAll();
    }

    @Transactional
    public ApplicationRequest assignOperators(Long requestId, List<Long> operatorIds) {
        ApplicationRequest req = repository.findById(requestId).orElseThrow();
        List<Operator> ops = operatorRepository.findAllById(operatorIds);
        req.getOperators().addAll(ops);
        req.setHandled(true);
        return repository.save(req);
    }

    @Transactional
    public ApplicationRequest removeOperator(Long requestId, Long operatorId) {
        ApplicationRequest req = repository.findById(requestId).orElseThrow();
        Operator op = operatorRepository.findById(operatorId).orElseThrow();
        req.getOperators().remove(op);
        return repository.save(req);
    }
}
