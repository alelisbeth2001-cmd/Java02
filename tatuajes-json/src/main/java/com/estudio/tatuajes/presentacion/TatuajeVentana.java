package com.estudio.tatuajes.presentacion;

import com.estudio.tatuajes.dominio.Tatuaje;
import com.estudio.tatuajes.infraestructura.TatuajeRepositorio;
import com.estudio.tatuajes.infraestructura.TatuajeRepositorioDB;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class TatuajeVentana implements TatuajeSalida {
    private String titulo;
    private int largo;
    private int alto;
    private TatuajeRepositorio repo;

    public TatuajeVentana(String titulo, int largo, int alto, TatuajeRepositorio repo) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
        this.repo = repo;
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
        panelLateral.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelLateral.add(formulario.getPanel(), BorderLayout.NORTH);

        ventana.add(panelLateral, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {
                    Tatuaje t = tabla.getTatuajeSeleccionado();
                    if (t != null) formulario.cargarDatos(t);
                }
            }
        );

        formulario.getBtnGrabar().addActionListener(
            e -> {
                Tatuaje nuevo = formulario.leerDatos();
                if (repo instanceof TatuajeRepositorioDB db) {
                    db.insert(nuevo);
                    JOptionPane.showMessageDialog(ventana, "Tatuaje grabado en MySQL");
                    formulario.limpiar();
                    ventana.dispose();
                    show(repo.getAll());
                }
            }
        );

        formulario.getBtnBorrar().addActionListener(e -> formulario.limpiar());

        ventana.setVisible(true);
    }
}

