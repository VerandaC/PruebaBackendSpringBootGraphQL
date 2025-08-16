package com.graphql.example.graphql;

import com.graphql.example.model.Etiqueta;
import com.graphql.example.model.Usuario;
import com.graphql.example.service.EtiquetaService;
import com.graphql.example.service.UsuarioService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class EtiquetaResolver {
    private final EtiquetaService etiquetas;
    private final UsuarioService usuarios;

    public EtiquetaResolver(EtiquetaService e, UsuarioService u){
        this.etiquetas = e; this.usuarios = u;
    }

    @QueryMapping
    public List<Etiqueta> etiquetasPorUsuario(@Argument Long usuarioId){
        Usuario u = usuarios.porId(usuarioId).orElseThrow();
        return etiquetas.porUsuario(u);
    }

    @MutationMapping
    public Etiqueta crearEtiqueta(@Argument Long usuarioId, @Argument String nombre){
        Usuario u = usuarios.porId(usuarioId).orElseThrow();
        return etiquetas.crear(u, nombre);
    }
}
