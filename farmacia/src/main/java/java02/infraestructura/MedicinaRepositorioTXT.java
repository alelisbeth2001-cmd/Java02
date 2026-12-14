package java02.infraestructura;

import java02.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;

public class MedicinaRepositorioTXT {

    // Atributos
    private String nombreArchivo;

    // Constructor, comparte el mismo nombre de su clase
    public MedicinaRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    public List<Medicina> getAll() {
        List<Medicina> lista = new ArrayList<>();
        try {
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));
            for (String fila : datos) {
                if (fila.trim().isEmpty()) {
                    continue;
                }
                String[] campos = fila.split(";");

                String codigo = campos[0];
                String nombre = campos[1];
                String laboratorio = campos[2];
                String precio = campos[3];
                String cantidad = campos[4];

                Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);
                lista.add(medicina);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo TXT: ", e);
        }
        return lista;
    }
}
