package java02.aplicacion;

import java02.dominio.Configuracion;
import java02.infraestructura.MedicinaRepositorio;
import java02.presentacion.MedicinaConsola;
import java02.presentacion.MedicinaHTML;
import java02.presentacion.MedicinaSalida;
import java02.presentacion.MedicinaVentana;

public class MedicinaSalidaFactory {
    // Metodos
    public static MedicinaSalida get(Configuracion config, MedicinaRepositorio repo) {
        switch (config.getTipoSalida()) {
            case "Consola" -> {
                return new MedicinaConsola();
            }
            case "HTML" -> {
                return new MedicinaHTML();
            }
            case "Ventana" -> {
                return new MedicinaVentana("Lista de Medicinas", 800, 600, repo);
            }
            default -> {
                throw new RuntimeException("El tipo de salida no está disponible");
            }
        }
    }
}
