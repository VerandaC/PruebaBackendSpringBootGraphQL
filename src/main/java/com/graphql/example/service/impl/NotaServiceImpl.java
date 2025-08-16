package com.graphql.example.service.impl;
import com.graphql.example.model.*;
import com.graphql.example.model.key.NotaEtiquetaId;
import com.graphql.example.repository.*;
import com.graphql.example.service.NotaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class NotaServiceImpl implements NotaService {
    private final NotaRepository notas;
    private final EtiquetaRepository etiquetas;
    private final NotaEtiquetaRepository notasEtiquetas;
    private final NotaVersionRepository versiones;

    public NotaServiceImpl(NotaRepository n, EtiquetaRepository e, NotaEtiquetaRepository ne, NotaVersionRepository v){
        this.notas = n; this.etiquetas = e; this.notasEtiquetas = ne; this.versiones = v;
    }

    @Override @Transactional
    public Nota crear(Usuario u, String titulo, String contenido, List<Long> etiquetaIds){
        Nota nota = notas.save(Nota.builder()
                .usuario(u).titulo(titulo).contenido(contenido)
                .archivada(false).fechaModificacion(Instant.now()).build());

        // Version inicial
        versiones.save(NotaVersion.builder()
                .nota(nota).titulo(titulo).contenido(contenido).build());

        if (etiquetaIds != null) {
            for (Long tagId : etiquetaIds) {
                Etiqueta et = etiquetas.findById(tagId).orElseThrow();
                NotaEtiqueta ne = NotaEtiqueta.builder()
                        .id(new NotaEtiquetaId(nota.getId(), et.getId()))
                        .nota(nota).etiqueta(et).build();
                notasEtiquetas.save(ne);
            }
        }
        return nota;
    }

    @Override
    public List<Nota> listarPorUsuario(Usuario u, Boolean archivada, String tituloContiene){
        if (archivada != null)
            return notas.findByUsuarioAndArchivada(u, archivada);
        if (tituloContiene != null && !tituloContiene.isBlank())
            return notas.findByUsuarioAndTituloContainingIgnoreCase(u, tituloContiene);
        return notas.findAll().stream().filter(n -> n.getUsuario().getId().equals(u.getId())).toList();
    }

    @Override public Optional<Nota> porId(Long id){ return notas.findById(id); }

    @Override
    public Nota archivar(Long notaId, boolean archivada){
        Nota n = notas.findById(notaId).orElseThrow();
        n.setArchivada(archivada);
        n.setFechaModificacion(Instant.now());
        return notas.save(n);
    }
}
