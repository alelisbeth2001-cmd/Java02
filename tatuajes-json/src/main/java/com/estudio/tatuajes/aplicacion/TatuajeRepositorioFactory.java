package com.estudio.tatuajes.aplicacion;

import com.estudio.tatuajes.infraestructura.TatuajeRepositorio;
import com.estudio.tatuajes.infraestructura.RepositorioTatuajes;

public class TatuajeRepositorioFactory {

    public static TatuajeRepositorio get(String tipoArchivo, String nombreArchivo) {
        if (tipoArchivo.equalsIgnoreCase("JSON")) {
            return new RepositorioTatuajes(nombreArchivo);
        }
        throw new IllegalArgumentException("Tipo de archivo no soportado: " + tipoArchivo);
    }
}
