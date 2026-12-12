
public class main {

	public static void main(String[] args) {
	
		Partida partida = new Partida();
		
		System.out.println("====== JUEGO DEL AHORCADO ======");
		System.out.println("Palabra de " + partida.getLongitud() + " letras:");
		System.out.println(partida.representarPalabra());
	}
}
