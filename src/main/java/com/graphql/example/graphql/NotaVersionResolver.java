package com.graphql.example.graphql;

import com.graphql.example.model.Nota;
import com.graphql.example.model.NotaVersion;
import com.graphql.example.service.NotaService;
import com.graphql.example.service.NotaVersionService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class NotaVersionResolver {
    private final NotaService notas;
    private final NotaVersionService versiones;

    public NotaVersionResolver(NotaService n, NotaVersionService v){
        this.notas = n; this.versiones = v;
    }

    @QueryMapping
    public List<NotaVersion> historialNota(@Argument Long notaId){
        Nota n = notas.porId(notaId).orElseThrow();
        return versiones.historial(n);
    }
}
