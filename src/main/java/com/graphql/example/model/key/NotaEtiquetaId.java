package com.graphql.example.model.key;

import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class NotaEtiquetaId implements Serializable {
    private Long notaId;
    private Long etiquetaId;
}
