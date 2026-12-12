package GUI;

import java.awt.*;

import javax.swing.*;

import javax.sound.sampled.*;

import Singleton.*;
import Dominio.*; 


public class VentanaPrincipal extends JFrame 
{
	private static Reproductor reproductor = new Reproductor();
	
	public  VentanaPrincipal() 
	{
		setSize(600,500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		getContentPane().add(createGUI());
		setVisible(true);
	}

	private static Component createGUI() {
		JPanel panel = new JPanel(new BorderLayout());
		
		JPanel lista = new JPanel();
		lista.setLayout(new BoxLayout(lista, BoxLayout.PAGE_AXIS));
		
		for (Archivo a: SistemaIMP.getInstancia().getArchivos())
		{
			String t = textoDe(a);
			JButton b = new JButton(t);
			b.setAlignmentX(Component.CENTER_ALIGNMENT);
			b.addActionListener(e -> reproductor.reproducir(a));
			lista.add(b);
		}
		JButton pausa = new JButton("Pausa /reaunidar)");
		pausa.addActionListener(e -> reproductor.pausarReanudar());
		JPanel controles = new JPanel();
		controles.add(pausa);
		
		panel.add(new JScrollPane(lista), BorderLayout.CENTER);
		panel.add(controles, BorderLayout.SOUTH);
		
		
		return panel;
	}

	private static String textoDe(Archivo a) {
		// TODO Auto-generated method stub
		if (a instanceof Cancion)
		{
			Cancion c = (Cancion) a;
			return c.getTitulo() + "-" + c.getArtista();
		}else {
			Podcast p = (Podcast) a;
			return p.getTituloEpisodio() + "-" + p.getNombrePodcast();
			}
	}
}