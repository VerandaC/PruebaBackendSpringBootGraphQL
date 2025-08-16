package com.graphql.example.graphql;

import com.graphql.example.model.FiltroEstado;
import com.graphql.example.model.Usuario;
import com.graphql.example.service.FiltroEstadoService;
import com.graphql.example.service.UsuarioService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.Optional;

@Controller
public class FiltroEstadoResolver {
    private final FiltroEstadoService filtros;
    private final UsuarioService usuarios;

    public FiltroEstadoResolver(FiltroEstadoService f, UsuarioService u){
        this.filtros = f; this.usuarios = u;
    }

    @MutationMapping
    public FiltroEstado guardarFiltro(@Argument Long usuarioId, @Argument String filtroJson){
        Usuario u = usuarios.porId(usuarioId).orElseThrow();
        return filtros.guardar(u, filtroJson);
    }

    @QueryMapping
    public Optional<FiltroEstado> ultimoFiltro(@Argument Long usuarioId){
        Usuario u = usuarios.porId(usuarioId).orElseThrow();
        return filtros.ultimo(u);
    }
}
