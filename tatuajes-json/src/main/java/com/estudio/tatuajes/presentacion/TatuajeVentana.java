package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TatuajeVentana implements TatuajeSalida {
    // atributos
    private String titulo;
    private int largo;
    private int alto;

    // constructores
    public TatuajeVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    // metodos
    @Override
    public void show(List<Tatuaje> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Tatuaje> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // configurar la tabla
        String[] columnas = {"ID", "Nombre del Tatuaje", "Insumos", "Precio"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Tatuaje tatuaje : lista) {
            Object[] fila = {
                tatuaje.getId(),
                tatuaje.getNombre(),
                tatuaje.getInsumos(),
                "$" + tatuaje.getPrecio()
            };
            modelo.addRow(fila);
        }

        JTable tabla = new JTable(modelo);
        JScrollPane panel = new JScrollPane(tabla);
        ventana.add(panel);
        ventana.setVisible(true);
    }
}
