package Dominio;


import javax.sound.sampled.*;
import java.io.File;
import java.util.ArrayList;

import Dominio.Archivo;

public class Reproductor {
	
	
	private Clip clip;
	private Archivo actual;
	
	
	public void reproducir(Archivo a) {      
		
	    detener();
	    
	    try {
	        AudioInputStream audio = AudioSystem.getAudioInputStream(new File(a.getRutaSonido()));
	        clip = AudioSystem.getClip();
	        clip.open(audio);
	        clip.start();
	        actual = a;                         
	    } catch (Exception e) {
	        System.out.println("No se ha podido reproducir el archivo");
	        
	        clip = null;
	    }
	}

	public void pausarReanudar()
	{
		if (clip == null) return;
		else if (clip.isRunning())
		{
			clip.stop();
		}
		else {
			clip.start();
		 	}
	}
	
	
	public Archivo actual()
	{
		return actual;
	}
	
	
	private void detener() {
		// TODO Auto-generated method stub
		if (clip != null)
		{
			clip.stop();
			clip.close();
			clip = null;
		}
	}

}