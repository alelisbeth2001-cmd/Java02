package java02.presentacion;

import java02.dominio.Medicina;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class MedicinaFormulario {
    private JPanel panel;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtLaboratorio;
    private JButton btnGrabar;
    private JButton btnBorrar;

    public MedicinaFormulario() {
        JLabel lblId = new JLabel("Id:");
        JLabel lblNombre = new JLabel("Medicina:");
        JLabel lblPrecio = new JLabel("Precio:");
        JLabel lblStock = new JLabel("Stock:");
        JLabel lblLaboratorio = new JLabel("Laboratorio:");

        this.txtId = new JTextField(12);
        this.txtNombre = new JTextField(12);
        this.txtPrecio = new JTextField(12);
        this.txtStock = new JTextField(12);
        this.txtLaboratorio = new JTextField(12);

        this.btnGrabar = new JButton("Grabar");
        this.btnBorrar = new JButton("Borrar");

        this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

        this.panel.add(lblId);
        this.panel.add(this.txtId);

        this.panel.add(lblNombre);
        this.panel.add(this.txtNombre);

        this.panel.add(lblPrecio);
        this.panel.add(this.txtPrecio);

        this.panel.add(lblStock);
        this.panel.add(this.txtStock);

        this.panel.add(lblLaboratorio);
        this.panel.add(this.txtLaboratorio);

        this.panel.add(this.btnGrabar);
        this.panel.add(this.btnBorrar);
    }

    public JPanel getPanel() { return this.panel; }
    public JButton getBtnGrabar() { return this.btnGrabar; }
    public JButton getBtnBorrar() { return this.btnBorrar; }

    public void cargarDatos(Medicina medicina) {
        this.txtId.setText(medicina.getCodigo());
        this.txtNombre.setText(medicina.getNombre());
        this.txtPrecio.setText(medicina.getPrecio());
        this.txtStock.setText(medicina.getCantidad());
        this.txtLaboratorio.setText(medicina.getLaboratorio());
    }

    public Medicina leerDatos() {
        return new Medicina(
            this.txtId.getText(),
            this.txtNombre.getText(),
            this.txtLaboratorio.getText(),
            this.txtPrecio.getText(),
            this.txtStock.getText()
        );
    }

    public void limpiar() {
        this.txtId.setText("");
        this.txtNombre.setText("");
        this.txtPrecio.setText("");
        this.txtStock.setText("");
        this.txtLaboratorio.setText("");
    }
}
