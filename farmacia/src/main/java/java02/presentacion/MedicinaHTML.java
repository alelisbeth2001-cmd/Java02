package java02.presentacion;

import java02.dominio.Medicina;
import java02.dominio.Configuracion;
import java02.aplicacion.ConfiguracionServicio;
import java02.aplicacion.ConfiguracionFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.nio.charset.StandardCharsets;

public class MedicinaHTML implements MedicinaSalida {

    @Override
    public void show(List<Medicina> lista) {
        String tabla = "<table border=\"1\">\n";
        tabla += "<tr><th>Código</th><th>Nombre</th><th>Laboratorio</th><th>Precio</th><th>Cantidad</th></tr>\n";

        for (Medicina medicina : lista) {
            String codigo = medicina.getCodigo();
            String nombre = medicina.getNombre();
            String laboratorio = medicina.getLaboratorio();
            String precio = medicina.getPrecio();
            String cantidad = medicina.getCantidad();

            String fila = "<tr>";
            fila += "<td>" + codigo + "</td>";
            fila += "<td>" + nombre + "</td>";
            fila += "<td>" + laboratorio + "</td>";
            fila += "<td>" + precio + "</td>";
            fila += "<td>" + cantidad + "</td>";
            fila += "</tr>\n";

            tabla += fila;
        }

        tabla += "</table>";

        try {
	Configuracion config = ConfiguracionFactory.get();

            String plantilla = Files.readString(Path.of(config.getNombrePlantillaHTML()));
            plantilla = plantilla.replace("<ListaMedicinas>", tabla);

            Files.writeString(Path.of(config.getNombreArchivoHTML()), plantilla, StandardCharsets.UTF_8);
        } catch (Exception e) {
		String mensaje = "Error al generar archivos de salida HTML";
            throw new RuntimeException("Error al generar HTML: ", e);
        }
    }
}
