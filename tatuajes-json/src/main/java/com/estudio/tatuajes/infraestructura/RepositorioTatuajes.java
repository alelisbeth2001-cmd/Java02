package com.estudio.tatuajes.infraestructura;

import com.estudio.tatuajes.dominio.Tatuaje;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RepositorioTatuajes implements TatuajeRepositorio {
    private String nombreArchivo;

    public RepositorioTatuajes(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Tatuaje> getAll() {
        try {
            String contenido = Files.readString(Path.of(this.nombreArchivo), StandardCharsets.UTF_8);
            Type tipoLista = new TypeToken<List<Tatuaje>>() {}.getType();
            return new Gson().fromJson(contenido, tipoLista);
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo JSON de tatuajes: ", e);
        }
    }
}
