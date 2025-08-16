package com.graphql.example.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="notas", indexes = {
        @Index(name="idx_notas_usuario", columnList = "usuario_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Nota {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="usuario_id")
    private Usuario usuario;

    @Column(nullable=false, length=200)
    private String titulo;

    @Column(columnDefinition="text")
    private String contenido;

    @Column(nullable=false)
    private boolean archivada = false;

    @Column(nullable=false)
    private Instant fechaCreacion = Instant.now();

    private Instant fechaModificacion;
}
