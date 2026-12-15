package com.estudio.tatuajes.dominio;

public class ValidadorTatuaje {

    public static void validar(Tatuaje t) throws Exception {
        if (t == null) {
            throw new Exception("El registro del tatuaje es nulo.");
        }
        if (t.getId() == null || t.getId().trim().isEmpty()) {
            throw new Exception("El ID del tatuaje no puede estar vacío.");
        }
        if (t.getNombre() == null || t.getNombre().trim().isEmpty()) {
            throw new Exception("El nombre del diseño no puede estar vacío (ID: " + t.getId() + ").");
        }
        if (t.getInsumos() == null || t.getInsumos().trim().isEmpty()) {
            throw new Exception("Los insumos son obligatorios para: " + t.getNombre());
        }

        try {
            double precioNum = Double.parseDouble(t.getPrecio());
            if (precioNum <= 0) {
                throw new Exception("El precio debe ser mayor a 0 en: " + t.getNombre());
            }
        } catch (NumberFormatException e) {
            throw new Exception("Formato de precio inválido ('" + t.getPrecio() + "') en: " + t.getNombre());
        }
    }
}
