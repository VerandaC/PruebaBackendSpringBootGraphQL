package com.graphql.example.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="notas_version")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class NotaVersion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="nota_id")
    private Nota nota;

    @Column(nullable=false, length=200)
    private String titulo;

    @Column(columnDefinition="text")
    private String contenido;

    @Column(nullable=false)
    private Instant fechaVersion = Instant.now();
}
