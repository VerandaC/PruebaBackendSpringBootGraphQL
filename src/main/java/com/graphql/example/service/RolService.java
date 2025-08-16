package com.graphql.example.service;
import com.graphql.example.model.Rol;
import java.util.List;

public interface RolService {
    Rol crear(String nombre);
    List<Rol> listar();
}
