package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TatuajeFormulario {
    private JPanel panel;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtInsumos;
    private JTextField txtPrecio;
    private JButton btnGrabar;
    private JButton btnBorrar;

    public TatuajeFormulario() {
        JLabel lblId = new JLabel("ID:");
        JLabel lblNombre = new JLabel("Tatuaje:");
        JLabel lblInsumos = new JLabel("Insumos:");
        JLabel lblPrecio = new JLabel("Precio:");

        this.txtId = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtInsumos = new JTextField(12);
        this.txtPrecio = new JTextField(12);

        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        this.panel = new JPanel(new GridLayout(5, 2, 5, 5));
        this.panel.add(lblId); this.panel.add(this.txtId);
        this.panel.add(lblNombre); this.panel.add(this.txtNombre);
        this.panel.add(lblInsumos); this.panel.add(this.txtInsumos);
        this.panel.add(lblPrecio); this.panel.add(this.txtPrecio);
        this.panel.add(this.btnGrabar); this.panel.add(this.btnBorrar);
    }

    public JPanel getPanel() { return this.panel; }
    public JButton getBtnGrabar() { return this.btnGrabar; }
    public JButton getBtnBorrar() { return this.btnBorrar; }

    public void cargarDatos(Tatuaje tatuaje) {
        this.txtId.setText(tatuaje.getId());
        this.txtNombre.setText(tatuaje.getNombre());
        this.txtInsumos.setText(tatuaje.getInsumos());
        this.txtPrecio.setText(tatuaje.getPrecio());
    }

    public Tatuaje leerDatos() {
        return new Tatuaje(
            this.txtId.getText(),
            this.txtNombre.getText(),
            this.txtInsumos.getText(),
            this.txtPrecio.getText()
        );
    }

    public void limpiar() {
        this.txtId.setText("");
        this.txtNombre.setText("");
        this.txtInsumos.setText("");
        this.txtPrecio.setText("");
    }
}
