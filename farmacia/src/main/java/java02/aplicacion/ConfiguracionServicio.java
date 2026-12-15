package java02.aplicacion;

import java02.dominio.Configuracion;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfiguracionServicio {

    public static Configuracion cargar(String rutaArchivo) {
        try {
            String contenido = Files.readString(Path.of(rutaArchivo));
            JsonObject json = JsonParser.parseString(contenido).getAsJsonObject();

            return new Configuracion(
                    json.get("tipoArchivo").getAsString(),
                    json.get("nombreArchivo").getAsString(),
                    json.get("tipoSalida").getAsString(),
                    json.get("nombreArchivoHTML").getAsString(),
                    json.get("nombrePlantillaHTML").getAsString()
            );
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo de configuración JSON: ", e);
        }
    }
}

