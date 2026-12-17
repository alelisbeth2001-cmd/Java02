package java02.presentacion;

import java02.dominio.Medicina;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MedicinaVentana implements MedicinaSalida {
    private String titulo;
    private int largo;
    private int alto;

    public MedicinaVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    @Override
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Medicina> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        ventana.setLayout(new BorderLayout(10, 10));

        MedicinaTabla tabla = new MedicinaTabla(lista);
        MedicinaFormulario formulario = new MedicinaFormulario();

        // Panel contenedor para evitar que el formulario se estire verticalmente
        JPanel panelLateral = new JPanel(new BorderLayout());
        panelLateral.add(formulario.getPanel(), BorderLayout.NORTH);

        // Formulario a la izquierda (WEST) y Tabla ocupando el centro (CENTER)
        ventana.add(panelLateral, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        ventana.setVisible(true);
    }
}
