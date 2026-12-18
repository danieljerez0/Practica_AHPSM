import java.io.Console;
import java.util.Iterator;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("====== JUEGO DEL AHORCADO ======");
		System.out.println("1) Modo individual (contra el sistema)");
		System.out.println("2) Modo de competición (dos jugadores)");
		System.out.print("Elige modo: ");
		String modo = sc.nextLine().trim();
		
		if(modo.equals("1")) {
			modoIndividual(sc);
		}
		else {
			modoCompeticion(sc);
		}

		sc.close();
	}
	
	private static void modoIndividual(Scanner sc) {
		Partida partida = new Partida();
		boolean resultado = jugar(sc, partida);
		
		if(resultado) {
			System.out.println("¡VICTORIA! Has adivinado la palabra: " + partida.getPalabra());
			System.out.println("Numero de errores: " + partida.getNumErrores());			
		}
		else {
			System.out.println("DERROTA. Has agotado los intentos. La palabra era: " + partida.getPalabra());
		}
	}
	
	private static void modoCompeticion(Scanner sc) {
		Jugador j1 = new Jugador(pedirNombre(sc,1));		
		Jugador j2 = new Jugador(pedirNombre(sc,2));
		Competicion competicion = new Competicion(j1, j2);
		
		while(!competicion.haTerminado()) {
			Jugador propone = competicion.getPropone();
			Jugador adivina = competicion.getAdivina();
			
			System.out.println("\n---Partida " + competicion.getPartidaActual() + " de " + competicion.TOTAL_PARTIDAS + "-------------------------------------------");
			System.out.println("Propone: " + propone.getNombre());
			System.out.println("Adivina: " + adivina.getNombre());
			
			Partida partida = new Partida(pedirPalabra(sc, propone));
			boolean resultado = jugar(sc, partida);
			
			Jugador ganador = competicion.registrarResultado(resultado);
			System.out.println("La palabra era: " + partida.getPalabra());
			System.out.println("Gana la partida: " + ganador.getNombre());
			System.out.println("Marcador: " + competicion.getMarcador());
		}
		
		System.out.println();
		System.out.println("====== GANADOR DE LA COMPETICION: " + competicion.getGanador().getNombre());
		System.out.println("Resultado final: " + competicion.getMarcador());
	}
	
	private static String pedirNombre(Scanner sc, int numero) {
		String nombre;
		do {
			System.out.print("Nombre del jugador " + numero + ":");
			nombre = sc.nextLine().trim();
		} while(nombre.isEmpty());
		
		return nombre;
	}
	
	private static String pedirPalabra(Scanner sc, Jugador propone) {
		Console consola = System.console();
		
		while(true) {
			String texto;
			String mensaje = propone.getNombre() + ", escribe la palabra: ";
			if(consola != null) {
				texto = new String(consola.readPassword(mensaje)).trim();
			}
			else {
				System.out.print(mensaje);
				texto = sc.nextLine().trim();
			}
			
			if(Partida.esPalabraValida(texto)) {
				for(int i=0; i<100; i++) System.out.println();
				return texto;
			}
			
			System.out.println("Palabra no válida");
		}
	}
	
	private static boolean jugar(Scanner sc, Partida partida) {
		while(!partida.esCompleta() && !partida.quedanIntentos()) {
			
			System.out.println("-----------------------------------------------------------");
			System.out.println("\n" + partida.representarAhorcado());
			System.out.println("\n" + partida.representarPalabra());
			
			System.out.println("Intentos restantes: " + partida.getErroresRestantes());
			
			if(!partida.getLetrasUsadas().isEmpty()) {
				System.out.println("Letras usadas: " + partida.getLetrasUsadas());
			}
			
			System.out.print("Introduce una letra: ");
			String entrada = sc.nextLine().trim();
			
			if(entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
				System.out.println("Entrada no válida: escribe una sola letra.");
				continue;
			}
			
			char letra= entrada.charAt(0);
			if(partida.letraYaUsada(letra)) {
				System.out.println("Ya habías introducido la letra '" + letra + "'.No pierdes ningún intento");
			}
			
			if(partida.adivinarLetra(letra)) {
				System.out.println("Acierto.");
			}
			else {
				System.out.println("Esa letra no está en la palabra.");
			}

		}

		System.out.println("-----------------------------------------------------------");
		System.out.println("\n" + partida.representarAhorcado());
		
		return partida.esCompleta();
	}
}
