import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Partida partida = new Partida();
		
		System.out.println("====== JUEGO DEL AHORCADO ======");
		while(!partida.esCompleta() && !partida.quedanIntentos()) {
			
			System.out.println("-----------------------------------------------------------");
			System.out.println("\n" + partida.representarAhorcado());
			System.out.println("\n" + partida.representarPalabra());
			
			System.out.println("Intentos restantes: " + partida.getErroresRestantes());
			System.out.print("Introduce una letra: ");
			String entrada = sc.nextLine().trim();
			
			if(entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
				System.out.println("Entrada no válida: escribe una sola letra.");
				continue;
			}
			
			if(partida.adivinarLetra(entrada.charAt(0))) {
				System.out.println("Acierto.");
			}
			else {
				System.out.println("Esa letra no está en la palabra.");
			}

		}

		System.out.println("-----------------------------------------------------------");
		System.out.println("\n" + partida.representarAhorcado());	
		
		if(partida.esCompleta()) {
			System.out.println("¡VICTORIA! Has adivinado la palabra: " + partida.getPalabra());
			System.out.println("Numero de errores: " + partida.getNumErrores());			
		}
		else {
			System.out.println("DERROTA. Has agotado los intentos. La palabra era: " + partida.getPalabra());
		}
		sc.close();
		
	}
}
