package com.graphql.example.graphql;

import com.graphql.example.model.Rol;
import com.graphql.example.service.RolService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;
import java.util.List;

@Controller
public class RolResolver {
    private final RolService service;
    public RolResolver(RolService service){ this.service = service; }

    @QueryMapping public List<Rol> roles(){ return service.listar(); }
    @MutationMapping public Rol crearRol(@Argument String nombre){ return service.crear(nombre); }
}
