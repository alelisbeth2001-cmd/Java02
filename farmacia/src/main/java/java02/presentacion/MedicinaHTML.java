package java02.presentacion;

import java02.dominio.Medicina;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.nio.charset.StandardCharsets;

public class MedicinaHTML implements MedicinaSalida {

    @Override
    public void show(List<Medicina> lista) {
        try {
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

            String plantilla = Files.readString(Path.of("plantillaHTML.txt"));
            plantilla = plantilla.replace("<ListaMedicinas>", tabla);

            System.out.println(plantilla);
            Files.writeString(Path.of("medicinas.html"), plantilla, StandardCharsets.UTF_8);

        } catch (Exception e) {
            throw new RuntimeException("Error al generar HTML: ", e);
        }
    }
}
