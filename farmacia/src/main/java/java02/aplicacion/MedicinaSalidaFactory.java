package java02.aplicacion;

import java02.dominio.Medicina;
import java02.presentacion.MedicinaSalida;
import java02.presentacion.MedicinaConsola;
import java02.presentacion.MedicinaHTML;
import java02.presentacion.MedicinaVentana;
import java.util.List;

public class MedicinaSalidaFactory {
    // Métodos
    public static MedicinaSalida get(String tipo) {
        switch(tipo) {
            case "Consola" -> { return new MedicinaConsola(); }
            case "HTML" -> { return new MedicinaHTML(); }
            case "Ventana" -> { return new MedicinaVentana("Lista de Medicinas", 800, 600); }
            default -> { throw new RuntimeException("El tipo de salida no está disponible"); }
        }
    }
}
