package com.estudio.tatuajes;

import com.estudio.tatuajes.dominio.*;
import com.estudio.tatuajes.aplicacion.*;
import com.estudio.tatuajes.infraestructura.TatuajeRepositorio;
import com.estudio.tatuajes.presentacion.GestorSalida;
import com.estudio.tatuajes.presentacion.TatuajeSalida;
import java.util.ArrayList;
import java.util.List;

public class LectorTatuajesJson {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionServicio.cargar("configuracion.json");

        TatuajeRepositorio repo = TatuajeRepositorioFactory.get(
                config.getTipoArchivo(),
                config.getNombreArchivo()
        );

        List<Tatuaje> tatuajesValidos = new ArrayList<>();
        for (Tatuaje t : repo.getAll()) {
            try {
                ValidadorTatuaje.validar(t);
                tatuajesValidos.add(t);
            } catch (Exception e) {
                System.err.println("Registro descartado -> " + e.getMessage());
            }
        }

        TatuajeSalida salida = new GestorSalida(config);
        salida.show(tatuajesValidos);
    }
}
