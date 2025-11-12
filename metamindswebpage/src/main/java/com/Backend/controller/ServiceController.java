package com.metaminds.controller;

import com.metaminds.model.ServiceEntity;
import com.metaminds.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@CrossOrigin
public class ServiceController {

    @Autowired
    private ServiceRepository serviceRepo;

    @GetMapping
    public List<ServiceEntity> all() {
        return serviceRepo.findAll();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ServiceEntity add(@RequestBody ServiceEntity s) {
        return serviceRepo.save(s);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ServiceEntity s) {
        return serviceRepo.findById(id).map(existing -> {
            existing.setName(s.getName());
            existing.setIcon(s.getIcon());
            existing.setDescription(s.getDescription());
            serviceRepo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (!serviceRepo.existsById(id)) return ResponseEntity.notFound().build();
        serviceRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }
}
