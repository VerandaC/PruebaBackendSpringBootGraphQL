package com.graphql.example.repository;
import com.graphql.example.model.Nota;
import com.graphql.example.model.NotaVersion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotaVersionRepository extends JpaRepository<NotaVersion, Long> {
    List<NotaVersion> findByNotaOrderByFechaVersionDesc(Nota nota);
}
