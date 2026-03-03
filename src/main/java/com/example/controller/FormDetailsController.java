package com.example.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.model.FormDetails;
import com.example.service.FormDetailsService;

@RestController
@RequestMapping("/api/formdetails")
@CrossOrigin(origins = "http://localhost:5173")
public class FormDetailsController {

    @Autowired
    private FormDetailsService service;

    // CREATE
    @PostMapping
    public ResponseEntity<FormDetails> create(@RequestBody FormDetails formDetails) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(formDetails));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<FormDetails>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<FormDetails> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<FormDetails> update(@PathVariable Long id,
                                               @RequestBody FormDetails formDetails) {
        return ResponseEntity.ok(service.update(id, formDetails));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}