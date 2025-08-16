package com.graphql.example.service.impl;
import com.graphql.example.model.FiltroEstado;
import com.graphql.example.model.Usuario;
import com.graphql.example.repository.FiltroEstadoRepository;
import com.graphql.example.service.FiltroEstadoService;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class FiltroEstadoServiceImpl implements FiltroEstadoService {
    private final FiltroEstadoRepository repo;
    public FiltroEstadoServiceImpl(FiltroEstadoRepository repo){ this.repo = repo; }

    @Override public FiltroEstado guardar(Usuario u, String json){
        return repo.save(FiltroEstado.builder().usuario(u).filtroJson(json).build());
    }
    @Override public Optional<FiltroEstado> ultimo(Usuario u){ return repo.findTopByUsuarioOrderByFechaGuardadoDesc(u); }
}
