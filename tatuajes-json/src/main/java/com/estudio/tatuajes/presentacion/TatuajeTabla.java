package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TatuajeTabla {
    private JScrollPane panel;
    private JTable tabla;
    private List<Tatuaje> lista;

    public TatuajeTabla(List<Tatuaje> lista) {
        this.lista = lista;
        String[] columnas = {"ID", "Nombre del Tatuaje", "Insumos", "Precio"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Tatuaje tatuaje : lista) {
            Object[] fila = {
                tatuaje.getId(),
                tatuaje.getNombre(),
                tatuaje.getInsumos(),
                tatuaje.getPrecio()
            };
            modelo.addRow(fila);
        }

        this.tabla = new JTable(modelo);
        this.panel = new JScrollPane(this.tabla);
    }

    public JScrollPane getPanel() { return this.panel; }
    public JTable getTabla() { return this.tabla; }

    public Tatuaje getTatuajeSeleccionado() {
        int fila = this.tabla.getSelectedRow();
        if (fila >= 0 && fila < this.lista.size()) {
            return this.lista.get(fila);
        }
        return null;
    }
}
