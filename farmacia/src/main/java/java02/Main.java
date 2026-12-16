package java02;

import java02.dominio.Configuracion;
import java02.dominio.Medicina;
import java02.aplicacion.ConfiguracionServicio;
import java02.aplicacion.MedicinaRepositorioFactory;
import java02.infraestructura.MedicinaRepositorio;
import java02.presentacion.MedicinaHTML;
import java.util.List;
import java02.presentacion.MedicinaSalida;
import java02.aplicacion.MedicinaSalidaFactory;


public class Main {
    public static void main(String[] args) {
        Configuracion config = ConfiguracionServicio.cargar("configuracion.json");

        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(
                config.getTipoArchivo(),
                config.getNombreArchivo() );

        List<Medicina> lista = repo.getAll();

      MedicinaSalida salida = MedicinaSalidaFactory.get(
			config.getTipoSalida());
		salida.show(lista);
    }
}
