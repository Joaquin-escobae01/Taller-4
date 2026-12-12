package Singleton;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import Dominio.Archivo;

public interface Sistema {
	
	void cargar(String linea);
	
	ArrayList<Archivo> getArchivos();
	}