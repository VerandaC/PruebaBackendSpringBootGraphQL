package com.graphql.example.repository;
import com.graphql.example.model.Etiqueta;
import com.graphql.example.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EtiquetaRepository extends JpaRepository<Etiqueta, Long> {
    List<Etiqueta> findByUsuario(Usuario usuario);
}
