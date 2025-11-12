package com.metaminds.service;

import com.metaminds.model.Role;
import com.metaminds.model.User;
import com.metaminds.repository.RoleRepository;
import com.metaminds.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepo.findByName("ADMIN").isEmpty()) {
            roleRepo.save(new Role(null, "ADMIN"));
        }
        if (roleRepo.findByName("USER").isEmpty()) {
            roleRepo.save(new Role(null, "USER"));
        }

        if (userRepo.findByUsername("admin").isEmpty()) {
            var adminRole = roleRepo.findByName("ADMIN").get();
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); // change in production
            admin.setFullName("MetaMinds Admin");
            admin.setRoles(Set.of(adminRole));
            userRepo.save(admin);
            System.out.println("Created default admin -> username: admin password: admin123");
        }
    }
}
