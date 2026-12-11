import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import com.google.gson.*;



public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            if (tipoArchivo.equals("TXT")) {
                List<String> datos = Files.readAllLines(Path.of(nombreArchivo));

                int contador = 0;
                // recorrer cada línea con un ciclo for
                for (String linea : datos) {
                    contador++;

                    // Separar cada dato por el punto y coma
                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];
                    String precio = campos[3];
                    String cantidad = campos[4];

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);
                    System.out.println(" " + contador + "-" +
                            medicina.getCodigo() + ":" +
                            medicina.getNombre() + "-" +
                            medicina.getLaboratorio() + "-" +
                            medicina.getPrecio() + "-" +
                            medicina.getCantidad());
                } // Cierra el ciclo for
            } else if (tipoArchivo.equals("JSON")) { // Caso 2: archivo JSON
                String contenido = Files.readString(Path.of(nombreArchivo));
		JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
		     
		int contador = 0;
		for(JsonElement fila : datos){
		   JsonObject campos = fila.getAsJsonObject();
		   Medicina medicina = new Medicina(
		        campos.get("codigo").getAsString(),
		        campos.get("nombre").getAsString(),
                        campos.get("laboratorio").getAsString(),
                        campos.get("precio").getAsString(),
                        campos.get("cantidad").getAsString()

		);
			contador++;
			System.out.println(" " + contador + " - " + medicina.getCodigo() + ":" + 			medicina.getNombre() + "-" + medicina.getLaboratorio() + "-" + medicina.getPrecio() + "-" + 	medicina.getCantidad());

		
		
		}



		System.out.println("Pendiente para implementacion.");
            }

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}
