package com.graphql.example.repository;
import com.graphql.example.model.Nota;
import com.graphql.example.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    List<Nota> findByUsuarioAndArchivada(Usuario usuario, boolean archivada);
    List<Nota> findByUsuarioAndTituloContainingIgnoreCase(Usuario usuario, String titulo);
}
