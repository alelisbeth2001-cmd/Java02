package com.estudio.tatuajes.aplicacion;

import com.estudio.tatuajes.dominio.Configuracion;
import com.estudio.tatuajes.infraestructura.RepositorioTatuajes;
import com.estudio.tatuajes.infraestructura.TatuajeRepositorio;
import com.estudio.tatuajes.infraestructura.TatuajeRepositorioDB;

public class TatuajeRepositorioFactory {
    public static TatuajeRepositorio get(Configuracion config) {
        switch (config.getTipoArchivo()) {
            case "JSON" -> {
                return new RepositorioTatuajes(config.getNombreArchivo());
            }
            case "DB", "MYSQL" -> {
                return new TatuajeRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
                );
            }
            default -> {
                throw new RuntimeException("Tipo de repositorio no soportado");
            }
        }
    }
}
