package java02;

import java02.dominio.Medicina;
import java02.infraestructura.MedicinaRepositorioTXT;
import java02.infraestructura.MedicinaRepositorioJSON;
import java02.presentacion.MedicinaConsola;
import java02.presentacion.MedicinaHTML; // <--- NUEVO: Importar la vista HTML
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // <--- NUEVO: Ahora pedimos 3 parámetros en lugar de 2
        if (args.length != 3) {
            System.out.println("Error: Se requiere el nombre del archivo, su tipo (JSON o TXT) y la salida (CONSOLA o HTML)");
            return;
        }

        String nombreArchivo = args[0];
        String tipoArchivo = args[1];
        String tipoSalida = args[2]; // <--- NUEVO: 3er parámetro para la salida
        List<Medicina> lista = new ArrayList<>();

        // Caso 1: archivo TXT
        if (tipoArchivo.equals("TXT")) {
            MedicinaRepositorioTXT repo = new MedicinaRepositorioTXT(nombreArchivo);
            lista = repo.getAll();
        }
        // Caso 2: archivo JSON
        else if (tipoArchivo.equals("JSON")) {
            MedicinaRepositorioJSON repo = new MedicinaRepositorioJSON(nombreArchivo);
            lista = repo.getAll();
        }

        // <--- NUEVO: Elegir el canal de presentación según el 3er parámetro
        if (tipoSalida.equals("CONSOLA")) {
            MedicinaConsola consola = new MedicinaConsola();
            consola.show(lista);
        } else if (tipoSalida.equals("HTML")) {
            MedicinaHTML html = new MedicinaHTML();
            html.show(lista);
        } else {
            System.out.println("Error: Tipo de salida no válido. Use CONSOLA o HTML.");
        }
    }
}
