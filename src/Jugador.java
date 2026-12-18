
public class Jugador {
	
	private String nombre;
	private int numVictorias;
	
	public Jugador(String nombre) {
		this.nombre = nombre;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public int getVictorias() {
		return numVictorias;
	}
	
	public void sumarVictoria() {
		this.numVictorias++;
	}
}
