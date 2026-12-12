package Dominio;

abstract public class Archivo {
	private String tipo;
	private String rutaSonido;
	private String rutaPortada;
	public Archivo(String tipo, String rutaSonido, String rutaPortada)
	{
		this.rutaPortada = rutaPortada;
		this.rutaSonido = rutaSonido;
		this.tipo = tipo;
		
	}
	public String getTipo() {
		return tipo;
	}
	public String getRutaSonido() {
		return rutaSonido;
	}
	public String getRutaPortada() {
		return rutaPortada;
	}
	
	
}
	
	

