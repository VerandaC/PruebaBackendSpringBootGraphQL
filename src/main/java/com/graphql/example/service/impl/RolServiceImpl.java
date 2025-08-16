package com.graphql.example.service.impl;
import com.graphql.example.model.Rol;
import com.graphql.example.repository.RolRepository;
import com.graphql.example.service.RolService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RolServiceImpl implements RolService {
    private final RolRepository repo;
    public RolServiceImpl(RolRepository repo){ this.repo = repo; }

    @Override public Rol crear(String nombre){ return repo.save(Rol.builder().nombre(nombre).build()); }
    @Override public List<Rol> listar(){ return repo.findAll(); }
}
