package factory;

import Dominio.Archivo;
import Dominio.Cancion;
import Dominio.Podcast;

public interface Factory {

	Archivo add(String linea);
	
}
