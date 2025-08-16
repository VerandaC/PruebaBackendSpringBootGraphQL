package com.graphql.example.graphql;

import com.graphql.example.model.Rol;
import com.graphql.example.model.Usuario;
import com.graphql.example.service.RolService;
import com.graphql.example.service.UsuarioService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class UsuarioResolver {
    private final UsuarioService usuarios;
    private final RolService roles;
    public UsuarioResolver(UsuarioService u, RolService r){ this.usuarios = u; this.roles = r; }

    @QueryMapping public List<Usuario> usuarios(){ return usuarios.listar(); }

    @MutationMapping
    public Usuario crearUsuario(@Argument String nombre, @Argument String email,
                                @Argument String passwordHash, @Argument String rolNombre){
        Rol rol = roles.crear(rolNombre); 
        return usuarios.crear(nombre, email, passwordHash, rol);
    }
}
