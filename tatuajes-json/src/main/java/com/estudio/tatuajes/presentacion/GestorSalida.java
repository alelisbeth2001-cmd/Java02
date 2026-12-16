package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Configuracion;
import com.estudio.tatuajes.dominio.Tatuaje;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GestorSalida implements TatuajeSalida {

    private Configuracion config;

    public GestorSalida(Configuracion config) {
        this.config = config;
    }

    @Override
    public void show(List<Tatuaje> lista) {
        if (config.getTipoSalida().equalsIgnoreCase("CONSOLA")) {
            int contador = 0;
            for (Tatuaje t : lista) {
                contador++;
                System.out.println(contador + " - " + t.toString());
            }
        } else if (config.getTipoSalida().equalsIgnoreCase("HTML")) {
            generarHtml(lista);
        }
    }

    private void generarHtml(List<Tatuaje> lista) {
        try {
            StringBuilder tabla = new StringBuilder();
            tabla.append("<table border=\"1\" cellpadding=\"8\">\n");
            tabla.append("  <tr><th>#</th><th>ID</th><th>Nombre</th><th>Insumos</th><th>Precio</th></tr>\n");

            int contador = 0;
            for (Tatuaje t : lista) {
                contador++;
                tabla.append("  <tr>")
                     .append("<td>").append(contador).append("</td>")
                     .append("<td>").append(t.getId()).append("</td>")
                     .append("<td>").append(t.getNombre()).append("</td>")
                     .append("<td>").append(t.getInsumos()).append("</td>")
                     .append("<td>$").append(t.getPrecio()).append("</td>")
                     .append("</tr>\n");
            }
            tabla.append("</table>");

            String plantilla = Files.readString(Path.of(config.getNombrePlantillaHTML()), StandardCharsets.UTF_8);
            plantilla = plantilla.replace("<ListaTatuajes>", tabla.toString());

            Files.writeString(Path.of(config.getNombreArchivoHTML()), plantilla, StandardCharsets.UTF_8);
            System.out.println("Archivo '" + config.getNombreArchivoHTML() + "' generado correctamente.");
        } catch (Exception e) {
            throw new RuntimeException("Error al generar HTML: ", e);
        }
    }
}


