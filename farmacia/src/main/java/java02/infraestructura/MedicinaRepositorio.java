package java02.infraestructura;

import java.util.List;
import java02.dominio.Medicina;

public interface MedicinaRepositorio {
    public List<Medicina> getAll();
}
