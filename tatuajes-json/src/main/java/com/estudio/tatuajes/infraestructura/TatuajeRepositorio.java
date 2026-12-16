package com.estudio.tatuajes.infraestructura;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.util.List;

public interface TatuajeRepositorio {
    public List<Tatuaje> getAll();
}
