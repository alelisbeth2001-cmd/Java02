package java02.infraestructura;

import java02.dominio.Medicina;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicinaRepositorioDB implements MedicinaRepositorio {
    private String database;
    private String user;
    private String password;
    private String sqlConsulta = "select codigo, nombre, laboratorio, precio, stock from medicina;";

    public MedicinaRepositorioDB(String database, String user, String password) {
        this.database = database;
        this.user = user;
        this.password = password;
    }

    @Override
    public List<Medicina> getAll() {
        List<Medicina> lista = new ArrayList<>();
        try {
            Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
            Statement stm = conn.createStatement();
            ResultSet res = stm.executeQuery(this.sqlConsulta);

            while (res.next()) {
                Medicina medicina = new Medicina(
                    res.getString("codigo"),
                    res.getString("nombre"),
                    res.getString("laboratorio"),
                    res.getString("precio"),
                    res.getString("stock")
                );
                lista.add(medicina);
            }
        } catch (Exception e) {
            String mensaje = "Error al consultar la base de datos";
            throw new RuntimeException(mensaje, e);
        }
        return lista;
    }
}
