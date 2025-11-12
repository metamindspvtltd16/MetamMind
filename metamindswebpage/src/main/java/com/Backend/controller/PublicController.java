package com.metaminds.controller;

import com.metaminds.repository.ServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public")
@CrossOrigin
public class PublicController {

    @Autowired
    private ServiceRepository serviceRepo;

    @GetMapping("/status")
    public java.util.Map<String,String> status() {
        return java.util.Map.of("status","ok");
    }

    @GetMapping("/services")
    public java.util.List<com.metaminds.model.ServiceEntity> services() {
        return serviceRepo.findAll();
    }
}
