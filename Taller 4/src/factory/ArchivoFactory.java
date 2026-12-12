package factory;

import Dominio.Archivo;
import Dominio.Cancion;
import Dominio.Podcast;

import java.util.ArrayList;

public class ArchivoFactory implements Factory
{
	
	
	public  Archivo add(String linea) {
		// TODO Auto-generated method stub
		
		
		
		try {
			String[] partes = linea.split(";");
			
			String tipo = partes[0];
			String rutaSonido = partes[4];
			String rutaPortada = partes[5];
			String aux_1 = partes[1];
			String aux_2 = partes[2];
			String aux_3 = partes[3];
			
			
			String aux_c, aux_p;
			aux_c = "cancion";
			aux_p = "podcast";
			
			if (tipo.equals(aux_c))
			{
				Cancion cancion = new Cancion(tipo, rutaSonido, rutaPortada, aux_1, aux_2, aux_3);
				return cancion;
			} else { 
				try {
					int numEpisodio = Integer.parseInt(aux_3);
					Podcast podcast = new Podcast(tipo, rutaSonido, rutaPortada, aux_1,aux_2, numEpisodio);
					return podcast;
				} catch (NumberFormatException e) {
					System.out.println("error en el archivo");
				}
					}
		} catch (ArrayIndexOutOfBoundsException e)  {
			System.out.println("no se a podido leer el archivo");
		}
		return null;
	}



	

}