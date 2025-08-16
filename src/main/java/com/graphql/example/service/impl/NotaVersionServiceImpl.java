package com.graphql.example.service.impl;
import com.graphql.example.model.Nota;
import com.graphql.example.model.NotaVersion;
import com.graphql.example.repository.NotaVersionRepository;
import com.graphql.example.service.NotaVersionService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotaVersionServiceImpl implements NotaVersionService {
    private final NotaVersionRepository repo;
    public NotaVersionServiceImpl(NotaVersionRepository repo){ this.repo = repo; }
    @Override public List<NotaVersion> historial(Nota nota){ return repo.findByNotaOrderByFechaVersionDesc(nota); }
}
