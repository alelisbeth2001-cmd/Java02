package java02.presentacion;

import java02.dominio.Medicina;
import java02.infraestructura.MedicinaRepositorio;
import java02.infraestructura.MedicinaRepositorioDB;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MedicinaVentana implements MedicinaSalida {
    private String titulo;
    private int largo;
    private int alto;
    private MedicinaRepositorio repo;

    public MedicinaVentana(String titulo, int largo, int alto, MedicinaRepositorio repo) {
        this.titulo = titulo;
        this.largo = largo;
        this.alto = alto;
        this.repo = repo;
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

        // Crear la MedicinaTabla
        MedicinaTabla tabla = new MedicinaTabla(lista);
        // Crear el formulario
        MedicinaFormulario formulario = new MedicinaFormulario();

        // Configuracion del lienzo de la ventana
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelIzquierdo.add(formulario.getPanel(), BorderLayout.NORTH);

        // Agregacion de los objetos a la ventana
        ventana.add(panelIzquierdo, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Configurar el evento click de la tabla de medicinas
        tabla.getTabla().getSelectionModel().addListSelectionListener(
            e -> {
                if (!e.getValueIsAdjusting()) {
                    Medicina medicina = tabla.getMedicinaSeleccionada();
                    if (medicina != null) formulario.cargarDatos(medicina);
                }
            }
        );

        // Configuracion evento click boton grabar
        formulario.getBtnGrabar().addActionListener(
            e -> {
                Medicina medicina = formulario.leerDatos();
                if (repo instanceof MedicinaRepositorioDB db) {
                    db.insert(medicina);
                    JOptionPane.showMessageDialog(ventana, "Medicina grabada");
                    formulario.limpiar();
                    ventana.dispose();
                    show(repo.getAll());
                }
            }
        );

        ventana.setVisible(true);
    }
}
