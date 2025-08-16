package com.graphql.example.repository;
import com.graphql.example.model.NotaEtiqueta;
import com.graphql.example.model.key.NotaEtiquetaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotaEtiquetaRepository extends JpaRepository<NotaEtiqueta, NotaEtiquetaId> { }
