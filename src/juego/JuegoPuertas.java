package juego;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JuegoPuertas {
	
	private static final String VERDE = "\u001B[32m";
	private static final String RESET = "\u001B[0m";
	private static final String ROJO = "\u001B[31m";
	private ArrayList<String> listaSinCambio;
	private ArrayList<String> listaCambio;
	private int contadorSinCambios;
	private int contadorConCambios;
	private int iteraciones;
	
	//Constructor del juego
	public JuegoPuertas(int iteraciones) {
		this.iteraciones = iteraciones;
		listaSinCambio = new ArrayList<String>();
		listaCambio = new ArrayList<String>();
	}
	
	private void inicializarSinCambios() {
		listaSinCambio.clear();
		int x = (int) Math.floor(Math.random()*3);
		listaSinCambio.addAll(Collections.nCopies(3, "caca"));
		listaSinCambio.set(x, "coche");
	}
	
	private void inicializarConCambios() {
		listaCambio.clear();
		int x = (int) Math.floor(Math.random()*3);
		listaCambio.addAll(Collections.nCopies(3, "caca"));
		listaCambio.set(x, "coche");
	}
	
	private double probabilidad(int contador) {
		
		return ((double)contador/this.iteraciones)*100;
	}
	
	private void sinCambio() {
		String select;
		contadorSinCambios = 0;
		
		for (int i = 0; i < iteraciones; i++) {
			inicializarSinCambios();
			int x = (int) Math.floor(Math.random()*3);
			select = listaSinCambio.get(x);
			
			if (select == "coche") {
				contadorSinCambios++;
			}
		}
		
		System.out.println(contadorSinCambios + " personas han ganado y " + (iteraciones - contadorSinCambios) 
				+ " persona has perdido: " + probabilidad(contadorSinCambios) + "% de victoria");
	}
	
	private void conCambio() {
		String select;
		contadorConCambios = 0;
		
		for (int i = 0; i < iteraciones; i++) {
			//Se rellenan las puertas
			inicializarConCambios();
			System.out.println("SITUACION INICIAL");
			mostrarPuertas(listaCambio);
			
			//El jugador elige una puerta entre las 3
			String puertaAbierta = "";
			int x = (int) Math.floor(Math.random()*3);
			if (x == 0) {puertaAbierta = "LA IZQUIERDA";}
			if (x == 1) {puertaAbierta = "EN MEDIO";}
			if (x == 2) {puertaAbierta = "LA DERECHA";}
			select = listaCambio.get(x);
			listaCambio.remove(x);
			System.out.println("\nEl jugador elige la puerta de " + puertaAbierta);
			mostrarPuertas(listaCambio);
			System.out.println("\t[" +select+"] -> Puerta elegida por el jugador");
			
			//Pablo Motos abre una puerta de las no elegidas y es un mierda
			for (int j = 0; j < listaCambio.size(); j++) {
				if (listaCambio.get(j) == "caca") {
					
					if (j == 0) {puertaAbierta = "izquierda";}
					else { puertaAbierta = "derecha";}
					
					System.out.println("\nPablo Motos abre la puerta de la " + puertaAbierta + " y dentro hay una mierda");
					listaCambio.set(j, "mierda(Abierta)");
					mostrarPuertas(listaCambio);
					System.out.println("\t[" +select+"] -> Puerta elegida por el jugador");
					listaCambio.remove(j);
					break;
				}
			}
			
			//El participante decide cambiar la puerta por la que queda sin abrir
			System.out.println("\nEl jugador decide cambiar su puerta");
			select = listaCambio.get(0);
			
			if (select == "coche") {
				System.out.println("\n"+VERDE +"EL JUGADOR SE LLEVA EL COCHE\n"+RESET);
				contadorConCambios++;
			} else {System.out.println("\n"+ROJO+"EL JUGADOR SE LLEVA UNA MIERDA\n"+RESET);}
			mostrarSeparador();
		}
		
		System.out.println(contadorConCambios + " personas han ganado y " + (iteraciones - contadorConCambios) 
				+ " persona has perdido: " + probabilidad(contadorConCambios) + "% de victoria");
	}
	
	private void mostrarPuertas(List<String> lista) {
		System.out.print("    ");
		for (String puerta : lista) {
			System.out.print("["+puerta+"] ");
		}
		System.out.println();
	}
	
	private void mostrarSeparador() {
		for (int j = 0; j < 50; j++) {
			System.out.print("-");
		}
		System.out.println();
	}
	
	public static void main(String[] args) {
		JuegoPuertas p = new JuegoPuertas(100000);
		System.out.println();
		for (int i = 0; i < 1; i++) {
			//p.sinCambio();
			p.conCambio();
			System.out.println();
			for (int j = 0; j < 50; j++) {
				System.out.print("-");
			}
			System.out.println("\n");
		}
			
	}
}
