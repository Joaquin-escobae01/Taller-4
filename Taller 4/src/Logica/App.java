package Logica;

import GUI.VentanaPrincipal;
import Singleton.SistemaIMP;

import java.util.ArrayList;

import Dominio.Archivo;
import Dominio.Cancion;
import Dominio.Podcast;


public class App {
	
	
	
	public static void main(String[] args)
	{
	
		SistemaIMP sistema = SistemaIMP.getInstancia();
		
		cargardatos(sistema);
		
	    VentanaPrincipal GUI = new VentanaPrincipal();
	}

	private static void cargardatos(SistemaIMP sistema) {
		// TODO Auto-generated method stub
		sistema.cargar("biblioteca.txt");
		
	}
	
	
		
		
		
		
	}

	
	

