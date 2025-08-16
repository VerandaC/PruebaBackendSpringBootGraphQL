package com.graphql.example.service;
import com.graphql.example.model.Nota;
import com.graphql.example.model.NotaVersion;
import java.util.List;

public interface NotaVersionService {
    List<NotaVersion> historial(Nota nota);
}
