package com.example.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.model.FormDetails;
import com.example.repository.FormDetailsRepository;

@Service
public class FormDetailsService {

    @Autowired
    private FormDetailsRepository repository;

    public FormDetails save(FormDetails formDetails) {
        return repository.save(formDetails);
    }

    public List<FormDetails> getAll() {
        return repository.findAll();
    }

    public FormDetails getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
    }

    public FormDetails update(Long id, FormDetails formDetails) {
        getById(id);
        formDetails.setId(id);
        return repository.save(formDetails);
    }

    public void delete(Long id) {
        getById(id);
        repository.deleteById(id);
    }
}