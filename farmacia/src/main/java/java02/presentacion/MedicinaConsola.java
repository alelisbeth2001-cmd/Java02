package java02.presentacion;

import java02.dominio.Medicina;

import java.util.List;




public class MedicinaConsola{
//Atributos
//Constructor
//Metodos
	public void show(List<Medicina> lista){
	int contador = 0;
	for (Medicina medicina: lista){
	contador++;
	System.out.println(" " +contador+ ":" +
                            medicina.getCodigo() + " : " +
                            medicina.getNombre() + " - " +
                            medicina.getLaboratorio() + " - " +
                            medicina.getPrecio() + " - " +
                            medicina.getCantidad());
                }

	}
}
