package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TatuajeTabla {
    private JScrollPane panel;

    public TatuajeTabla(List<Tatuaje> lista) {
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
        this.panel = new JScrollPane(tabla);
    }

    public JScrollPane getPanel() {
        return this.panel;
    }
}
