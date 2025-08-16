package com.graphql.example.repository;
import com.graphql.example.model.FiltroEstado;
import com.graphql.example.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FiltroEstadoRepository extends JpaRepository<FiltroEstado, Long> {
    Optional<FiltroEstado> findTopByUsuarioOrderByFechaGuardadoDesc(Usuario usuario);
}
