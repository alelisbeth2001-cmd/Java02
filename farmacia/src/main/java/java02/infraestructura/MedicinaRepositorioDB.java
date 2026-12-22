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
    private String sqlConsultaPorCodigo = "select 1 from medicina where codigo = ?;";
    private String sqlInsertar = "insert into medicina (codigo, nombre, laboratorio, precio, stock) values (?, ?, ?, ?, ?);";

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

    public boolean existe(String codigo) {
        try {
            Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
            PreparedStatement stm = conn.prepareStatement(this.sqlConsultaPorCodigo);
            stm.setString(1, codigo);
            ResultSet res = stm.executeQuery();
            return res.next();
        } catch (Exception e) {
            String mensaje = "Error al verificar si existe una medicina en la BD";
            throw new RuntimeException(mensaje, e);
        }
    }

    public boolean insert(Medicina medicina) {
	//Validar si el codigo es repetido
	if (existe(medicina.getCodigo()) ) {
	throw new RuntimeException("El codigode la medicina ya existe en la BD");
}
	//Insertar la nueva medicina
        try {
            Connection conn = DriverManager.getConnection(this.database, this.user, this.password);
            PreparedStatement stm = conn.prepareStatement(this.sqlInsertar);
	//Colocar los datos de medicina en el Statement
            stm.setString(1, medicina.getCodigo());
            stm.setString(2, medicina.getNombre());
            stm.setString(3, medicina.getLaboratorio());
            stm.setString(4, medicina.getPrecio());
            stm.setString(5, medicina.getCantidad());
	//Obtener el resultset
	    return stm.executeUpdate() > 0;
            
        } catch (Exception e) {
            String mensaje = "Error al insertar la medicina en la BD";
            throw new RuntimeException(mensaje, e);
        }
    }
}


