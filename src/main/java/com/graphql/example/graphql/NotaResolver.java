package com.graphql.example.graphql;

import com.graphql.example.model.Nota;
import com.graphql.example.model.Usuario;
import com.graphql.example.service.NotaService;
import com.graphql.example.service.UsuarioService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class NotaResolver {
    private final NotaService notas;
    private final UsuarioService usuarios;

    public NotaResolver(NotaService n, UsuarioService u){
        this.notas = n; this.usuarios = u;
    }

    @QueryMapping
    public List<Nota> notasPorUsuario(@Argument Long usuarioId,
                                      @Argument Boolean archivada,
                                      @Argument String tituloContiene){
        Usuario u = usuarios.porId(usuarioId).orElseThrow();
        return notas.listarPorUsuario(u, archivada, tituloContiene);
    }

    @MutationMapping
    public Nota crearNota(@Argument Long usuarioId,
                          @Argument String titulo,
                          @Argument String contenido,
                          @Argument List<Long> etiquetaIds){
        Usuario u = usuarios.porId(usuarioId).orElseThrow();
        return notas.crear(u, titulo, contenido, etiquetaIds);
    }

    @MutationMapping
    public Nota archivarNota(@Argument Long notaId, @Argument boolean archivada){
        return notas.archivar(notaId, archivada);
    }
}
