package com.estudio.tatuajes.infraestructura;

import com.estudio.tatuajes.dominio.Tatuaje;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class RepositorioTatuajes implements TatuajeRepositorio {

    private String nombreArchivo;

    public RepositorioTatuajes(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Tatuaje> getAll() {
        try (InputStream is = getClass().getResourceAsStream(nombreArchivo);
             InputStreamReader reader = new InputStreamReader(is, StandardCharsets.UTF_8)) {
            return new Gson().fromJson(reader, new TypeToken<List<Tatuaje>>(){}.getType());
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo JSON de tatuajes: ", e);
        }
    }
}
