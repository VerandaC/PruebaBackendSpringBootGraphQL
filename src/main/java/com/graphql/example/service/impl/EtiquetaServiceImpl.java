package com.graphql.example.service.impl;
import com.graphql.example.model.Etiqueta;
import com.graphql.example.model.Usuario;
import com.graphql.example.repository.EtiquetaRepository;
import com.graphql.example.service.EtiquetaService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EtiquetaServiceImpl implements EtiquetaService {
    private final EtiquetaRepository repo;
    public EtiquetaServiceImpl(EtiquetaRepository repo){ this.repo = repo; }

    @Override public Etiqueta crear(Usuario u, String nombre){
        return repo.save(Etiqueta.builder().usuario(u).nombre(nombre).build());
    }
    @Override public List<Etiqueta> porUsuario(Usuario u){ return repo.findByUsuario(u); }
}
