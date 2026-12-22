package com.estudio.tatuajes.infraestructura;

import com.estudio.tatuajes.dominio.Tatuaje;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TatuajeRepositorioDB implements TatuajeRepositorio {
    private String database;
    private String user;
    private String password;
    private String sqlConsulta = "select id, nombre, insumos, precio from tatuaje;";

    public TatuajeRepositorioDB(String database, String user, String password) {
        this.database = database;
        this.user = user;
        this.password = password;
    }

    @Override
    public List<Tatuaje> getAll() {
        List<Tatuaje> lista = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(this.sqlConsulta);

            while (res.next()) {
                Tatuaje tatuaje = new Tatuaje(
                    res.getString("id"),
                    res.getString("nombre"),
                    res.getString("insumos"),
                    res.getString("precio")
                );
                lista.add(tatuaje);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al consultar la base de datos de tatuajes", e);
        }
        return lista;
    }
}
