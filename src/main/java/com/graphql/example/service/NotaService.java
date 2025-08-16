package com.graphql.example.service;
import com.graphql.example.model.*;
import java.util.List;
import java.util.Optional;

public interface NotaService {
    Nota crear(Usuario usuario, String titulo, String contenido, List<Long> etiquetaIds);
    List<Nota> listarPorUsuario(Usuario usuario, Boolean archivada, String tituloContiene);
    Optional<Nota> porId(Long id);
    Nota archivar(Long notaId, boolean archivada);
}
