package java02;

import java02.dominio.Configuracion;
import java02.dominio.Medicina;
import java02.infraestructura.MedicinaRepositorio;
import java02.aplicacion.MedicinaRepositorioFactory;
import java02.presentacion.MedicinaSalida;
import java02.aplicacion.MedicinaSalidaFactory;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Configuracion config = new Configuracion();

        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config);

        List<Medicina> lista = repo.getAll();

        MedicinaSalida salida = MedicinaSalidaFactory.get(config.getTipoSalida());
        salida.show(lista);
    }
}
