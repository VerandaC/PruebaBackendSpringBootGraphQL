package com.graphql.example.service;
import com.graphql.example.model.Rol;
import com.graphql.example.model.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    Usuario crear(String nombre, String email, String passwordHash, Rol rol);
    Optional<Usuario> porId(Long id);
    Optional<Usuario> porEmail(String email);
    List<Usuario> listar();
}
