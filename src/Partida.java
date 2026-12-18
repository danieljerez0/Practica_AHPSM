import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class Partida {
	
	public static int MAX_ERRORES = 6;

	private static String[] ListaPalabras = {
			"ordenador", "software", "hardware", "variable", "compilador", "clase", "metodo", "funcion"
	};
	
	private String palabra;
	private boolean[] encontradas;
	private int nErrores;
	
	private Set<Character> letrasUsadas = new TreeSet<>();
	
	public Partida() {
		int num = new Random().nextInt(ListaPalabras.length);
		this(ListaPalabras[num]);
	}
	
	public Partida(String palabra) {
		this.palabra= palabra.toLowerCase();
		this.encontradas = new boolean[palabra.length()];
		this.nErrores=0;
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
	
	public int getNumErrores() {
		return nErrores;
	}
	
	public int getErroresRestantes() {
		return MAX_ERRORES - nErrores;
	}
	
	/**
	 * Recibe una letra y descubre todas sus posiciones
	 * @param letra
	 * @return true si la letra está en la palabra
	 */
	public boolean adivinarLetra(char letra) {
		letra = Character.toLowerCase(letra);
		if(letrasUsadas.contains(letra)) return false;
		
		letrasUsadas.add(letra);
		boolean acierto= false;
		
		for(int i=0; i<palabra.length(); i++) {
			if(palabra.charAt(i) == letra) {
				encontradas[i] = true;
				acierto = true;
			}
		}
		
		if(!acierto) nErrores++;
		
		return acierto;
	}
	
	public boolean esCompleta() {
		for(boolean d : encontradas) {
			if(!d) return false;
		}
		return true;
	}
	
	public boolean quedanIntentos() {
		return nErrores >= MAX_ERRORES;
	}
	
	public String representarAhorcado() {
		char cabeza, tronco, brazoIzq, brazoDer, piernaIzq, piernaDer;
		
		if(nErrores >=1) cabeza = 'O';
		else cabeza = ' ';
		
		if(nErrores >=2) tronco = '|';
		else tronco = ' ';
		
		if(nErrores >=3) brazoIzq = '/';
		else brazoIzq = ' ';
		
		if(nErrores >=4) brazoDer = '\\';
		else brazoDer = ' ';
		
		if(nErrores >=5) piernaIzq = '/';
		else piernaIzq = ' ';
		
		if(nErrores >=6) piernaDer = '\\';
		else piernaDer = ' ';
		
		return "  +---+\n" +
			   "  |   |\n" +
			   "  " + cabeza + "   |\n" +
			   " " + brazoIzq + tronco + brazoDer + "  |\n" +
			   " " + piernaIzq + " " + piernaDer + "  |\n" +
			   "      |\n" +
			   "=========";
	}
	
	public static boolean esPalabraValida(String texto) {
		if(texto ==null | texto.isEmpty()) 
			return false;
		
		for(int i = 0; i< texto.length(); i++) {
			if(!Character.isLetter(texto.charAt(i))) return false;
		}
		
		return true;
	}
	
	public boolean letraYaUsada(char letra) {
		return letrasUsadas.contains(Character.toLowerCase(letra));
	}
	
	public String getLetrasUsadas() {
		StringBuilder sb = new StringBuilder();
		for(char c : letrasUsadas) {
			sb.append(c).append(' ');
		}
		
		return sb.toString().trim();
	}
}
