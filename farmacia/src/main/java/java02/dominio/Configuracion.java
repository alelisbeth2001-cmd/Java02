package java02.dominio;

public class Configuracion{
	//atributos

	private String tipoArchivo;
	private String nombreArchivo;
	private String tipoSalida;
	private String nombreArchivoHTML;
	private String nombrePlantillaHTML;
//constructores

public Configuracion(){
	this.tipoArchivo	= "";
	this.nombreArchivo	= "";
	this.tipoSalida		= "";
	this.nombreArchivoHTML 	= "";
	this.nombrePlantillaHTML= "";
}

	//constructor
	public Configuracion (
	String tipoArchivo,
	String nombreArchivo,
	String tipoSalida,
	String nombreArchivoHTML,
	String nombrePlantillaHTML

  ){
	this.tipoArchivo	= tipoArchivo;
	this.nombreArchivo	= nombreArchivo;
	this.tipoSalida		= tipoSalida;
	this.nombreArchivoHTML 	= nombreArchivoHTML;
	this.nombrePlantillaHTML = nombrePlantillaHTML;


}

	//métodos getters
	public String getTipoArchivo()		{return tipoArchivo;}
	public String getNombreArchivo()	{return nombreArchivo;}
	public String getTipoSalida()		{return tipoSalida;}
	public String getNombreArchivoHTML()	{return nombreArchivoHTML;}
	public String getNombrePlantillaHTML()	{return nombrePlantillaHTML;}

}
