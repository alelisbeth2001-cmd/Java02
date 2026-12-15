package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class GestorSalida {

    public void mostrar(List<Tatuaje> lista, String tipoSalida) {
        if (tipoSalida.equalsIgnoreCase("CONSOLA")) {
            imprimirConsola(lista);
        } else if (tipoSalida.equalsIgnoreCase("HTML")) {
            generarHtml(lista);
        } else if (tipoSalida.equalsIgnoreCase("LOG")) {
            generarLog(lista);
        } else {
            System.out.println("Tipo de salida no soportado. Use CONSOLA, HTML o LOG.");
        }
    }

    private void imprimirConsola(List<Tatuaje> lista) {
        int contador = 0;
        for (Tatuaje t : lista) {
            contador++;
            System.out.println(contador + " - " + t.toString());
        }
    }

    private void generarLog(List<Tatuaje> lista) {
        try {
            StringBuilder sb = new StringBuilder("=== REPORTE DE TATUAJES VÁLIDOS ===\n");
            for (Tatuaje t : lista) {
                sb.append("[INFO] ").append(t.toString()).append("\n");
            }
            Files.writeString(Path.of("tatuajes.log"), sb.toString());
            System.out.println("Archivo 'tatuajes.log' generado correctamente.");
        } catch (Exception e) {
            System.err.println("Error al generar el archivo LOG: " + e.getMessage());
        }
    }

    private void generarHtml(List<Tatuaje> lista) {
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"es\">\n");
        html.append("<head>\n");
        html.append("  <meta charset=\"UTF-8\">\n");
        html.append("  <title>Catálogo de Tatuajes</title>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("  <h1>Catálogo de Tatuajes Validados</h1>\n");
        html.append("  <table border=\"1\" cellpadding=\"8\">\n");
        html.append("    <thead>\n");
        html.append("      <tr>\n");
        html.append("        <th>#</th>\n");
        html.append("        <th>ID</th>\n");
        html.append("        <th>Nombre</th>\n");
        html.append("        <th>Insumos</th>\n");
        html.append("        <th>Precio</th>\n");
        html.append("      </tr>\n");
        html.append("    </thead>\n");
        html.append("    <tbody>\n");

        int contador = 0;
        for (Tatuaje t : lista) {
            contador++;
            html.append("      <tr>\n");
            html.append("        <td>").append(contador).append("</td>\n");
            html.append("        <td>").append(t.getId()).append("</td>\n");
            html.append("        <td>").append(t.getNombre()).append("</td>\n");
            html.append("        <td>").append(t.getInsumos()).append("</td>\n");
            html.append("        <td>$").append(t.getPrecio()).append("</td>\n");
            html.append("      </tr>\n");
        }

        html.append("    </tbody>\n");
        html.append("  </table>\n");
        html.append("</body>\n");
        html.append("</html>");

        try {
            Files.writeString(Path.of("tatuajes.html"), html.toString());
            System.out.println("Archivo 'tatuajes.html' generado correctamente.");
        } catch (Exception e) {
            System.err.println("Error al generar el archivo HTML: " + e.getMessage());
        }
    }
}

