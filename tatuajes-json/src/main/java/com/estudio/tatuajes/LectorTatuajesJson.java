package com.estudio.tatuajes;

import com.estudio.tatuajes.dominio.Tatuaje;
import com.estudio.tatuajes.dominio.ValidadorTatuaje;
import com.estudio.tatuajes.infraestructura.RepositorioTatuajes;
import com.estudio.tatuajes.presentacion.GestorSalida;
import java.util.ArrayList;
import java.util.List;

public class LectorTatuajesJson {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Error: Se requiere indicar el tipo de salida (CONSOLA, HTML o LOG)");
            return;
        }

        String tipoSalida = args[0];
        RepositorioTatuajes repositorio = new RepositorioTatuajes();
        GestorSalida gestorSalida = new GestorSalida();
        List<Tatuaje> tatuajesValidos = new ArrayList<>();

        try {
            List<Tatuaje> todos = repositorio.cargarDesdeJson("/tatuajes.json");

            for (Tatuaje t : todos) {
                try {
                    ValidadorTatuaje.validar(t);
                    tatuajesValidos.add(t);
                } catch (Exception e) {
                    System.err.println("Registro descartado -> " + e.getMessage());
                }
            }

            gestorSalida.mostrar(tatuajesValidos, tipoSalida);

        } catch (Exception e) {
            System.err.println("Error crítico en el sistema: " + e.getMessage());
        }
    }
}
