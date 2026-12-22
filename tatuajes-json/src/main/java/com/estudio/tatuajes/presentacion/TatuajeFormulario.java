package com.estudio.tatuajes.presentacion;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TatuajeFormulario {
    private JPanel panel;

    public TatuajeFormulario() {
        JLabel lblId = new JLabel("ID:");
        JTextField txtId = new JTextField(12);

        JLabel lblNombre = new JLabel("Tatuaje:");
        JTextField txtNombre = new JTextField(12);

        JLabel lblInsumos = new JLabel("Insumos:");
        JTextField txtInsumos = new JTextField(12);

        JLabel lblPrecio = new JLabel("Precio:");
        JTextField txtPrecio = new JTextField(12);

        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");

        this.panel = new JPanel(new GridLayout(5, 2, 5, 5));

        this.panel.add(lblId);
        this.panel.add(txtId);

        this.panel.add(lblNombre);
        this.panel.add(txtNombre);

        this.panel.add(lblInsumos);
        this.panel.add(txtInsumos);

        this.panel.add(lblPrecio);
        this.panel.add(txtPrecio);

        this.panel.add(btnGrabar);
        this.panel.add(btnBorrar);
    }

    public JPanel getPanel() {
        return this.panel;
    }
}
