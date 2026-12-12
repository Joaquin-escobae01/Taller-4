package Dominio;

public class Podcast extends Archivo
{
	
	private String tituloEpisodio;
	private String nombrePodcast;
	private int numeroEpisodio;
	
	public Podcast(String tipo, String rutaSonido, String rutaPortada, String tituloEpisodio, String nombrePodcast, int numeroEpisodio) {
		super(tipo, rutaSonido, rutaPortada);
		
		this.nombrePodcast = nombrePodcast;
		this.numeroEpisodio = numeroEpisodio;
		this.tituloEpisodio = tituloEpisodio;
	}

	public String getTituloEpisodio() {
		return tituloEpisodio;
	}

	public String getNombrePodcast() {
		return nombrePodcast;
	}

	public int getNumeroEpisodio() {
		return numeroEpisodio;
	}


} 

