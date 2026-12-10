package com.estudio.tatuajes;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class LectorTatuajesJson {

    public static void main(String[] args) {
        String rutaRecurso = "/tatuajes.json";
        InputStream flujoArchivo = LectorTatuajesJson.class.getResourceAsStream(rutaRecurso);

        if (flujoArchivo == null) {
            System.out.println("No se encontro el archivo JSON en: " + rutaRecurso);
            return;
        }

        Gson gson = new Gson();
        Type tipoListaTatuajes = new TypeToken<List<Tatuaje>>() {}.getType();

        try (InputStreamReader lector = new InputStreamReader(flujoArchivo, StandardCharsets.UTF_8)) {
            List<Tatuaje> tatuajes = gson.fromJson(lector, tipoListaTatuajes);

            System.out.println("=== CATALOGO DE TATUAJES MINIMALISTAS DE DINOSAURIOS ===");
            for (Tatuaje t : tatuajes) {
                System.out.println("ID: " + t.getId()
                        + " | Diseno: " + t.getNombre()
                        + " | Insumos: " + t.getInsumos()
                        + " | Precio: $" + t.getPrecio());
            }
        } catch (Exception e) {
            System.out.println("Error al leer el archivo JSON: " + e.getMessage());
        }
    }
}