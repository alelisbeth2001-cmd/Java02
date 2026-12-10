import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            String nombreArchivo = "datos.txt";
            // leer todas las líneas del archivo
            List<String> datos = Files.readAllLines(Path.of(nombreArchivo));

            int contador = 0;
            // recorrer cada línea con un ciclo for
            for (String linea : datos) {
                contador++;
                
                // Separar cada dato por el punto y coma
                String[] campos = linea.split(";");

	String codigo =campos[0];
	String nombre =campos[1];
	String laboratorio =campos[2];
	String precio =campos[3];
	String cantidad =campos[4];

                
        Medicina medicina = new Medicina(codigo,nombre,laboratorio,precio,cantidad);
                System.out.println(" " + contador + "-" + 
					medicina.getCodigo() + ":" + 
					medicina.getNombre() + "-" + 
					medicina.getLaboratorio() + "-" + 
					medicina.getPrecio() + "-" + 
					medicina.getCantidad() );
                }

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}
