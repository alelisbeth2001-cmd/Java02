package com.estudio.tatuajes;

import java.util.ArrayList;
import java.util.List;

public class LectorTatuajesJson {
    public static void main(String[] args) {
        RepositorioTatuajes repositorio = new RepositorioTatuajes();
        GestorSalida gestorSalida = new GestorSalida();
        List<Tatuaje> tatuajesValidos = new ArrayList<>();

        try {
            // 1. Leer el JSON desde el repositorio
            List<Tatuaje> todos = repositorio.cargarDesdeJson("/tatuajes.json");

            // 2. Validar cada tatuaje antes de aceptarlo
            for (Tatuaje t : todos) {
                try {
                    ValidadorTatuaje.validar(t);
                    tatuajesValidos.add(t);
                } catch (Exception e) {
                    System.err.println("Registro descartado -> " + e.getMessage());
                }
            }

            // 3. Exportar por el canal que elija el usuario (Consola, Log o HTML)
            gestorSalida.exportar(tatuajesValidos);

        } catch (Exception e) {
            System.err.println("Error crítico en el sistema: " + e.getMessage());
        }
    }
}
