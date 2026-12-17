package java02.aplicacion;

import java02.dominio.Configuracion;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConfiguracionFactory {
    public static Configuracion get() {
        try {
            String contenido = Files.readString(Path.of("configuracion.json"));
            JsonObject campos = JsonParser.parseString(contenido).getAsJsonObject();
            return new Configuracion(
                campos.get("tipoArchivo").getAsString(),
                campos.get("nombreArchivo").getAsString(),
                campos.get("tipoSalida").getAsString(),
                campos.get("nombreArchivoHTML").getAsString(),
                campos.get("nombrePlantillaHTML").getAsString()
            );
        } catch (Exception e) {
            throw new RuntimeException("Error lectura archivo JSON: ", e);
        }
    }
}
