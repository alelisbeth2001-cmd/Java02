package java02.dominio;

public class Medicina
{
	//definición de atributos
	private String codigo ;
	private String nombre;
	private String laboratorio;
	private String precio;
	private String cantidad;

	//método constructor
	public Medicina(String codigo, String nombre, String laboratorio, String precio, String cantidad){
	this.codigo = codigo;
	this.nombre = nombre;
	this.laboratorio = laboratorio;
	this.precio = precio;
	this.cantidad = cantidad;
	}

	//Metodos para acceder a los atributos
	public String getCodigo(){
	return this.codigo;
	}
	public String getNombre(){
	return this.nombre;
	}
	public String getLaboratorio(){
	return this.laboratorio;
	}
	public String getPrecio(){
	return this.precio;
	}
	public String getCantidad(){
	return this.cantidad;
	}

}