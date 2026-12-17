package com.estudio.tatuajes.aplicacion;

import com.estudio.tatuajes.dominio.Configuracion;
import com.estudio.tatuajes.presentacion.GestorSalida;
import com.estudio.tatuajes.presentacion.TatuajeSalida;
import com.estudio.tatuajes.presentacion.TatuajeVentana;

public class TatuajeSalidaFactory {

    public static TatuajeSalida get(Configuracion config) {
        switch (config.getTipoSalida()) {
            case "Consola", "CONSOLA" -> { return new GestorSalida(config); }
            case "HTML" -> { return new GestorSalida(config); }
            case "Ventana", "VENTANA" -> { return new TatuajeVentana("Catálogo de Tatuajes", 800, 600); }
            default -> { throw new RuntimeException("El tipo de salida no está disponible: " + config.getTipoSalida()); }
        }
    }
}
