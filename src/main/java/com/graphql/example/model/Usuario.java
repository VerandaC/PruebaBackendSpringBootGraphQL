package com.graphql.example.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="usuarios", indexes = {
        @Index(name="idx_usuarios_email", columnList = "email", unique = true)
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=120)
    private String nombre;

    @Column(nullable=false, unique=true, length=180)
    private String email;

    @Column(nullable=false, length=200)
    private String passwordHash;

    @ManyToOne(optional=false) @JoinColumn(name="rol_id")
    private Rol rol;

    @Column(nullable=false)
    private Instant fechaCreacion = Instant.now();
}
