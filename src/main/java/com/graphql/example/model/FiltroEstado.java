package com.graphql.example.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="filtro_estado", indexes = {
        @Index(name="idx_filtro_usuario", columnList = "usuario_id")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class FiltroEstado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="usuario_id")
    private Usuario usuario;

    // Guardamos como String; en PostgreSQL será jsonb (ver columnDefinition)
    @Column(columnDefinition = "jsonb", nullable=false)
    private String filtroJson;

    @Column(nullable=false)
    private Instant fechaGuardado = Instant.now();
}
