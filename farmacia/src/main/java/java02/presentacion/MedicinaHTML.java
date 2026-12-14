package java02.presentacion;

import java02.dominio.Medicina;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class MedicinaHTML {

    public void show(List<Medicina> lista) {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"es\">\n");
        html.append("<head>\n");
        html.append("  <meta charset=\"UTF-8\">\n");
        html.append("  <title>Inventario de Medicinas</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("  <h1>Lista de Medicinas</h1>\n");
        html.append("  <table border=\"1\" cellpadding=\"8\">\n");
        html.append("    <thead>\n");
        html.append("      <tr>\n");
        html.append("        <th>#</th>\n");
        html.append("        <th>Código</th>\n");
        html.append("        <th>Nombre</th>\n");
        html.append("        <th>Laboratorio</th>\n");
        html.append("        <th>Precio</th>\n");
        html.append("        <th>Cantidad</th>\n");
        html.append("      </tr>\n");
        html.append("    </thead>\n");
        html.append("    <tbody>\n");

        int contador = 0;
        for (Medicina m : lista) {
            contador++;
            html.append("      <tr>\n");
            html.append("        <td>").append(contador).append("</td>\n");
            html.append("        <td>").append(m.getCodigo()).append("</td>\n");
            html.append("        <td>").append(m.getNombre()).append("</td>\n");
            html.append("        <td>").append(m.getLaboratorio()).append("</td>\n");
            html.append("        <td>").append(m.getPrecio()).append("</td>\n");
            html.append("        <td>").append(m.getCantidad()).append("</td>\n");
            html.append("      </tr>\n");
        }

        html.append("    </tbody>\n");
        html.append("  </table>\n");
        html.append("</body>\n");
        html.append("</html>");

        try {
            // Escribe el resultado directamente en el archivo medicinas.html
            Files.writeString(Path.of("medicinas.html"), html.toString());
            System.out.println("Archivo 'medicinas.html' generado correctamente.");
        } catch (Exception e) {
            System.err.println("Error al generar el archivo HTML: " + e.getMessage());
        }
    }
}
