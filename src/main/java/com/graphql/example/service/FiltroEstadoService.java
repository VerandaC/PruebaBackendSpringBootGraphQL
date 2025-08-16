package com.graphql.example.service;
import com.graphql.example.model.FiltroEstado;
import com.graphql.example.model.Usuario;
import java.util.Optional;

public interface FiltroEstadoService {
    FiltroEstado guardar(Usuario usuario, String filtroJson);
    Optional<FiltroEstado> ultimo(Usuario usuario);
}
