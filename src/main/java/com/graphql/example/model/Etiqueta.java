package com.graphql.example.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="etiquetas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Etiqueta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false) @JoinColumn(name="usuario_id")
    private Usuario usuario;

    @Column(nullable=false, length=80)
    private String nombre;
}
