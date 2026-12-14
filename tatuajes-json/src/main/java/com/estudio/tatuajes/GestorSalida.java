package com.estudio.tatuajes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class GestorSalida {

    public void exportar(List<Tatuaje> tatuajesValidos) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Seleccione el canal de salida:");
        System.out.println("1. Consola");
        System.out.println("2. Archivo de registro (salida.log)");
        System.out.println("3. Reporte Web (salida.html)");
        System.out.print("Opción: ");

        String opcion = scanner.nextLine();

        try {
            switch (opcion) {
                case "1":
                    imprimirConsola(tatuajesValidos);
                    break;
                case "2":
                    generarLog(tatuajesValidos);
                    break;
                case "3":
                    generarHtml(tatuajesValidos);
                    break;
                default:
                    System.out.println("Opción no válida. Mostrando en consola por defecto:");
                    imprimirConsola(tatuajesValidos);
            }
        } catch (Exception e) {
            System.err.println("Error al generar la salida: " + e.getMessage());
        }
    }

    private void imprimirConsola(List<Tatuaje> lista) {
        for (Tatuaje t : lista) {
            System.out.println(t.toString());
        }
    }

    private void generarLog(List<Tatuaje> lista) throws Exception {
        StringBuilder sb = new StringBuilder("=== REPORTE DE TATUAJES VÁLIDOS ===\n");
        for (Tatuaje t : lista) {
            sb.append("[INFO] ").append(t.toString()).append("\n");
        }
        Files.writeString(Path.of("salida.log"), sb.toString());
        System.out.println("Archivo 'salida.log' creado correctamente.");
    }

    private void generarHtml(List<Tatuaje> lista) throws Exception {
        StringBuilder html = new StringBuilder();
        html.append("<html><head><meta charset='UTF-8'><title>Catálogo de Tatuajes</title></head><body>");
        html.append("<h1>Catálogo de Tatuajes Validados</h1><table border='1' cellpadding='8'>");
        html.append("<tr><th>ID</th><th>Nombre</th><th>Insumos</th><th>Precio</th></tr>");

        for (Tatuaje t : lista) {
            html.append("<tr>")
                .append("<td>").append(t.getId()).append("</td>")
                .append("<td>").append(t.getNombre()).append("</td>")
                .append("<td>").append(t.getInsumos()).append("</td>")
                .append("<td>$").append(t.getPrecio()).append("</td>")
                .append("</tr>");
        }

        html.append("</table></body></html>");
        Files.writeString(Path.of("salida.html"), html.toString());
        System.out.println("Archivo 'salida.html' creado correctamente.");
    }
}
