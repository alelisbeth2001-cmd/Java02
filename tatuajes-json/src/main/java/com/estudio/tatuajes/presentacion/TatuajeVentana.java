package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class TatuajeVentana implements TatuajeSalida {
    private String titulo;
    private int largo;
    private int alto;

    public TatuajeVentana(String titulo, int largo, int alto) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
    }

    @Override
    public void show(List<Tatuaje> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Tatuaje> lista) {
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(largo, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        ventana.setLayout(new BorderLayout(10, 10));

        TatuajeTabla tabla = new TatuajeTabla(lista);
        TatuajeFormulario formulario = new TatuajeFormulario();

        JPanel panelLateral = new JPanel(new BorderLayout());
        panelLateral.add(formulario.getPanel(), BorderLayout.NORTH);

        ventana.add(panelLateral, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        ventana.setVisible(true);
    }
}
