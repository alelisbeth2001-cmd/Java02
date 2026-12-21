package java02.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Configuracion {
    private static String ARCHIVOCONFIG = "configuracion.json";

    private String tipoArchivo;
    private String nombreArchivo;
    private String tipoSalida;
    private String nombreArchivoHTML;
    private String nombrePlantillaHTML;
    private String dbDataBase;
    private String dbUser;
    private String dbPassword;

    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));
            JsonElement elemento = JsonParser.parseString(contenido);
            JsonObject fila = elemento.getAsJsonObject();

            this.tipoArchivo = fila.get("tipoArchivo").getAsString();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.nombreArchivoHTML = fila.get("nombreArchivoHTML").getAsString();
            this.nombrePlantillaHTML = fila.get("nombrePlantillaHTML").getAsString();
            this.dbDataBase = fila.get("DB_DataBase").getAsString();
            this.dbUser = fila.get("DB_User").getAsString();
            this.dbPassword = fila.get("DB_Password").getAsString();
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo de configuracion", e);
        }
    }

    public String getTipoArchivo() { return tipoArchivo; }
    public String getTipoEntrada() { return tipoArchivo; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivoHTML() { return nombreArchivoHTML; }
    public String getNombrePlantillaHTML() { return nombrePlantillaHTML; }
    public String getDB_Database() { return dbDataBase; }
    public String getDB_User() { return dbUser; }
    public String getDB_Password() { return dbPassword; }
}
