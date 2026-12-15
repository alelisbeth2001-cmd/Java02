package java02.aplicacion;

import java02.infraestructura.MedicinaRepositorio;
import java02.infraestructura.MedicinaRepositorioTXT;
import java02.infraestructura.MedicinaRepositorioJSON;

public class MedicinaRepositorioFactory {

    public static MedicinaRepositorio get(String tipoArchivo, String nombreArchivo) {
        if (tipoArchivo.equals("TXT")) {
            return new MedicinaRepositorioTXT(nombreArchivo);
        } else if (tipoArchivo.equals("JSON")) {
            return new MedicinaRepositorioJSON(nombreArchivo);
        }
        throw new IllegalArgumentException("Tipo de archivo no soportado: " + tipoArchivo);
    }
}
