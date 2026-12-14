package java02.infraestructura;

import java02.dominio.Medicina;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Path;
import java.nio.file.Files;
import com.google.gson.*;

public class MedicinaRepositorioJSON {
    // Atributos
    private String nombreArchivo;

    // Constructor
    public MedicinaRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Metodos
    public List<Medicina> getAll() {
        List<Medicina> lista = new ArrayList<>();
        try {
            String contenido = Files.readString(Path.of(nombreArchivo));
            JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

            for (JsonElement fila : datos) {
                JsonObject campos = fila.getAsJsonObject();

                String codigo = campos.get("codigo").getAsString();
                String nombre = campos.get("nombre").getAsString();
                String laboratorio = campos.get("laboratorio").getAsString();
                String precio = campos.get("precio").getAsString();
                String cantidad = campos.get("cantidad").getAsString();

                Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);
                lista.add(medicina);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON:", e);
        }
        return lista;
    }
}
