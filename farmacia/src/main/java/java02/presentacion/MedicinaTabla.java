package java02.presentacion;

import java02.dominio.Medicina;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla {
    private JScrollPane panel;
    private JTable tabla;
    private List<Medicina> lista;

    public MedicinaTabla(List<Medicina> lista) {
        this.lista = lista;
        String[] columnas = {"Codigo", "Nombre", "Laboratorio", "Precio", "Cantidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Medicina m : lista) {
            Object[] fila = {
                m.getCodigo(),
                m.getNombre(),
                m.getLaboratorio(),
                m.getPrecio(),
                m.getCantidad()
            };
            modelo.addRow(fila);
        }

        this.tabla = new JTable(modelo);
        this.panel = new JScrollPane(this.tabla);
    }

    public JScrollPane getPanel() {
        return this.panel;
    }

    public JTable getTabla() {
        return this.tabla;
    }

    public Medicina getMedicinaSeleccionada() {
        int fila = this.tabla.getSelectedRow();
        if (fila >= 0 && fila < this.lista.size()) {
            return this.lista.get(fila);
        }
        return null;
    }
}
