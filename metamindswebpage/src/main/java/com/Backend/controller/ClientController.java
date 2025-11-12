package com.metaminds.controller;

import com.metaminds.model.ClientLogo;
import com.metaminds.repository.ClientLogoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin
public class ClientController {

    private final Path uploadDir = Paths.get("uploads/clients").toAbsolutePath();

    @Autowired
    private ClientLogoRepository clientRepo;

    public ClientController() throws IOException {
        Files.createDirectories(uploadDir);
    }

    @GetMapping
    public List<ClientLogo> all() {
        return clientRepo.findAll();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('ADMIN')")
    public ClientLogo upload(@RequestPart("file") MultipartFile file) throws IOException {
        String original = StringUtils.cleanPath(file.getOriginalFilename());
        String ext = "";
        int i = original.lastIndexOf('.');
        if (i > 0) ext = original.substring(i);
        String fname = UUID.randomUUID().toString() + ext;
        Path target = uploadDir.resolve(fname);
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
        ClientLogo cl = new ClientLogo();
        cl.setFilename(fname);
        cl.setOriginalName(original);
        cl.setContentType(file.getContentType());
        return clientRepo.save(cl);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> delete(@PathVariable Long id) throws IOException {
        return clientRepo.findById(id).map(c -> {
            try {
                Files.deleteIfExists(uploadDir.resolve(c.getFilename()));
                clientRepo.deleteById(id);
                return ResponseEntity.ok(Map.of("deleted", true));
            } catch (IOException e) {
                return ResponseEntity.status(500).body(Map.of("error", "delete failed"));
            }
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/file/{filename}")
    public ResponseEntity<byte[]> serveFile(@PathVariable String filename) throws IOException {
        Path f = uploadDir.resolve(filename);
        if (!Files.exists(f)) return ResponseEntity.notFound().build();
        byte[] data = Files.readAllBytes(f);
        String ct = Files.probeContentType(f);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(ct)).body(data);
    }
}
