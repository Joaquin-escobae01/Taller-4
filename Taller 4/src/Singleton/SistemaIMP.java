package Singleton;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

import Dominio.*;
import factory.*;



public class SistemaIMP implements Sistema{
	
	private static SistemaIMP instancia;
	private ArrayList<Archivo> archivos = new ArrayList<>();
	
	private ArchivoFactory f = new ArchivoFactory();

	private  SistemaIMP() {
	   
	}
	public static SistemaIMP getInstancia() {
		
		if (instancia == null) {instancia = new SistemaIMP();}
		return instancia;
		
	}
	
	
	public ArrayList <Archivo> getArchivos() {
		return archivos;
	}
	
	@Override
	
	public void cargar(String ruta)
	{
	try (Scanner arch = new Scanner(new File(ruta));){
				
				while(arch.hasNextLine()) {
					String linea = arch.nextLine();
					try {
						Archivo a = f.add(linea);
						if (a != null)
						{
							archivos.add(a);
						}
						} catch (Exception e) {
						// TODO Auto-generated catch block
						System.out.println("ha ocurrido un error");
					}
					
				}
			
				
			} catch (FileNotFoundException e) { System.out.println("no se ha encontrado el archivo");}
			
			
			
			
		}
	 public ArrayList<Cancion> getCanciones() {
	        ArrayList<Cancion> res = new ArrayList<>();
	        for (Archivo a : archivos) {
	            if (a.getTipo().equals("cancion")) res.add((Cancion) a);
	        }
	        return res;
	    }

	    public ArrayList<Podcast> getPodcasts() {
	        ArrayList<Podcast> res = new ArrayList<>();
	        for (Archivo a : archivos) {
	            if (a.getTipo().equals("podcast")) res.add((Podcast) a);
	        }
	        return res;
	    }
	
}
