package com.graphql.example.service.impl;
import com.graphql.example.model.Rol;
import com.graphql.example.model.Usuario;
import com.graphql.example.repository.UsuarioRepository;
import com.graphql.example.service.UsuarioService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository repo;
    public UsuarioServiceImpl(UsuarioRepository repo){ this.repo = repo; }

    @Override public Usuario crear(String n, String e, String p, Rol r){
        return repo.save(Usuario.builder().nombre(n).email(e).passwordHash(p).rol(r).build());
    }
    @Override public Optional<Usuario> porId(Long id){ return repo.findById(id); }
    @Override public Optional<Usuario> porEmail(String email){ return repo.findByEmail(email); }
    @Override public List<Usuario> listar(){ return repo.findAll(); }
}
