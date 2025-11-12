package com.metaminds.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "client_logos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class ClientLogo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String filename;
    private String originalName;
    private String contentType;
}
