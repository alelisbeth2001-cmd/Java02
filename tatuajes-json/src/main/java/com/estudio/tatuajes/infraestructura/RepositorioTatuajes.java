package com.estudio.tatuajes.infraestructura;

import com.estudio.tatuajes.dominio.Tatuaje;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class RepositorioTatuajes {

    public List<Tatuaje> cargarDesdeJson(String rutaRecurso) throws Exception {
        InputStream flujo = getClass().getResourceAsStream(rutaRecurso);
        if (flujo == null) {
            throw new Exception("No se encontró el archivo: " + rutaRecurso);
        }

        try (InputStreamReader lector = new InputStreamReader(flujo, StandardCharsets.UTF_8)) {
            Type tipoLista = new TypeToken<List<Tatuaje>>() {}.getType();
            List<Tatuaje> listaCruda = new Gson().fromJson(lector, tipoLista);
            return listaCruda != null ? listaCruda : new ArrayList<>();
        }
    }
}
