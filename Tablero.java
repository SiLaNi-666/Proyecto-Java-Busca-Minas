package BuscaMinas;

import java.util.Random;

public class Tablero {

	private Casilla[][] tablero;
	private int numMinas;
	private int numFilas;
	private int numColumnas;

	/**
	 * 
	 * @param numMinas
	 * @param numFilas
	 * @param numColumnas 
	 * Se pasan como parametro el nº de minas, filas y columnas,
	 * las casillas irán vacias.
	 */
	public Tablero(int numMinas, int numFilas, int numColumnas) {

		this.numMinas = numMinas;
		this.numFilas = numFilas;
		this.numColumnas = numColumnas;
		tablero = new Casilla[numFilas][numColumnas];
		
		// inicializo el tablero con numMinas
		inicializarTablero(numMinas);
	}

	/**
	 * Metodo para rellenar el tablero con minas de manera aleatoria y calcular
	 * los numeros de cada casilla en base a las minas que hay en las casillas de
	 * alrededor.
	 * @param numFilas
	 * @param numColumnas
	 * @return
	 */
	public Tablero inicializarTablero(int numMinas) {
		Random aleatorio = new Random();
		
		int posicionI = aleatorio.nextInt(numFilas);
		int posicionJ = aleatorio.nextInt(numColumnas);
		
		// Pondré en esa posicion una mina siempre y cuando no haya uina mina ya y no
		// haya alzanzado el lim de mionas
		
		
		
		
		
	}

}
