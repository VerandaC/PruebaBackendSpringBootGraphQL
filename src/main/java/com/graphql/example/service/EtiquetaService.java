package com.graphql.example.service;
import com.graphql.example.model.Etiqueta;
import com.graphql.example.model.Usuario;
import java.util.List;

public interface EtiquetaService {
    Etiqueta crear(Usuario usuario, String nombre);
    List<Etiqueta> porUsuario(Usuario usuario);
}
