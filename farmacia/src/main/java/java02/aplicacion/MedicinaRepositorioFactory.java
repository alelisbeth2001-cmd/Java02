package java02.aplicacion;

import java02.dominio.Configuracion;
import java02.infraestructura.MedicinaRepositorio;
import java02.infraestructura.MedicinaRepositorioDB;
import java02.infraestructura.MedicinaRepositorioJSON;
import java02.infraestructura.MedicinaRepositorioTXT;

public class MedicinaRepositorioFactory {
    public static MedicinaRepositorio get(Configuracion config) {
        switch (config.getTipoEntrada()) {
            case "TXT" -> {
                return new MedicinaRepositorioTXT(config.getNombreArchivo());
            }
            case "JSON" -> {
                return new MedicinaRepositorioJSON(config.getNombreArchivo());
            }
            case "DB", "MYSQL" -> {
                return new MedicinaRepositorioDB(
                    config.getDB_Database(),
                    config.getDB_User(),
                    config.getDB_Password()
                );
            }
            default -> {
                throw new RuntimeException("El tipo de archivo o fuente de datos no está contemplado");
            }
        }
    }
}
