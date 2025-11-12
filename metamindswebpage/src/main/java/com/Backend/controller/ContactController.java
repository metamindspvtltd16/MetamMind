package com.metaminds.controller;

import com.metaminds.model.ContactMessage;
import com.metaminds.repository.ContactMessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin
public class ContactController {

    @Autowired
    private ContactMessageRepository contactRepo;

    @PostMapping
    public ResponseEntity<?> send(@RequestBody ContactMessage msg) {
        msg.setCreatedAt(LocalDateTime.now());
        contactRepo.save(msg);
        return ResponseEntity.ok(java.util.Map.of("saved", true));
    }
}
