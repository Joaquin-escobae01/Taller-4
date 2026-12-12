package Dominio;

import java.util.ArrayList;


public class Cancion extends Archivo{
	private String Titulo;
	private String Artista;
	private String Genero;
	
	public Cancion(String tipo, String rutaSonido, String rutaPortada, String Titulo, String Artista, String Genero) {
		super(tipo, rutaSonido, rutaPortada);
		this.Titulo = Titulo;
		this.Artista = Artista;
		this.Genero = Genero;
		
	}


	public String getTitulo() {
		return Titulo;
	}


	public String getArtista() {
		return Artista;
	}


	public String getGenero() {
		return Genero;
	}
	
	
}
