package com.graphql.example.model;

import com.graphql.example.model.key.NotaEtiquetaId;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="notas_etiquetas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class NotaEtiqueta {

    @EmbeddedId
    private NotaEtiquetaId id;

    @ManyToOne(optional=false) @MapsId("notaId")
    @JoinColumn(name="nota_id")
    private Nota nota;

    @ManyToOne(optional=false) @MapsId("etiquetaId")
    @JoinColumn(name="etiqueta_id")
    private Etiqueta etiqueta;
}
