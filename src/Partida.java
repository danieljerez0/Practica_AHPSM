import java.util.Random;

public class Partida {

	private static String[] ListaPalabras = {
			"ordenador", "software", "hardware", "variable", "compilador", "clase", "metodo", "funcion"
	};
	
	private String palabra;
	private boolean[] encontradas;
	
	public Partida() {
		int num = new Random().nextInt(ListaPalabras.length);
		this(ListaPalabras[num]);
	}
	
	public Partida(String palabra) {
		this.palabra= palabra.toLowerCase();
		this.encontradas = new boolean[palabra.length()];
	}
	
	public String representarPalabra() {
		StringBuilder sb = new StringBuilder();
		for(int i=0; i< palabra.length(); i++) {
			if(encontradas[i])
				sb.append(palabra.charAt(i));
			else
				sb.append('_');
			
			if(i<palabra.length() - 1) {
				sb.append(' ');
			}
		}
		return sb.toString();
	}
	
	public int getLongitud() {
		return palabra.length();
	}
	
	public String getPalabra() {
		return palabra;
	}
	
	/**
	 * Recibe una letra y descubre todas sus posiciones
	 * @param letra
	 * @return true si la letra está en la palabra
	 */
	public boolean adivinarLetra(char letra) {
		letra = Character.toLowerCase(letra);
		boolean acierto= false;
		
		for(int i=0; i<palabra.length(); i++) {
			if(palabra.charAt(i) == letra) {
				encontradas[i] = true;
				acierto = true;
			}
		}
		return acierto;
	}
	
	public boolean esCompleta() {
		for(boolean d : encontradas) {
			if(!d) return false;
		}
		return true;
	}
}
