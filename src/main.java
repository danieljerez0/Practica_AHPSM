import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Partida partida = new Partida();
		
		System.out.println("====== JUEGO DEL AHORCADO ======");
		while(!partida.esCompleta()) {
			System.out.println("\n" + partida.representarPalabra());
			System.out.print("Introduce una letra: ");
			String entrada = sc.nextLine().trim();
			
			if(entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
				System.out.println("Entrada no válida: escribe una sola letra.");
				continue;
			}
			
			if(partida.adivinarLetra(entrada.charAt(0))) {
				System.out.println("Acierto");
			}
			else {
				System.out.println("Esa letra no está en la palabra.");
			}
		}
		
		System.out.println("\n" + "La palabra era: "+ partida.representarPalabra());
		sc.close();
		
	}
}
