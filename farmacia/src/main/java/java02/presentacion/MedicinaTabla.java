package java02.presentacion;

import java02.dominio.Medicina;
import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla {
    private JScrollPane panel;

    public MedicinaTabla(List<Medicina> lista) {
        String[] columnas = {"Codigo", "Medicina", "Laboratorio", "Precio", "Cantidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Medicina medicina : lista) {
            Object[] fila = {
                medicina.getCodigo(),
                medicina.getNombre(),
                medicina.getLaboratorio(),
                medicina.getPrecio(),
                medicina.getCantidad()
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
