
public class Competicion {
	public int TOTAL_PARTIDAS=5;
	public int VICTORIAS_NECESARIAS=3;
	
	private Jugador[] jugadores;
	private int partidasJugadas;
	
	public Competicion(Jugador j1, Jugador j2) {
		this.jugadores = new Jugador[] {j1, j2};
		this.partidasJugadas=0;
	}
	
	public int getPartidaActual(){
		return partidasJugadas+1;
	}
	
	public Jugador getPropone() {
		return jugadores[partidasJugadas % 2];
	}
	
	public Jugador getAdivina() {
		return jugadores[(partidasJugadas+1) % 2];
	}
	
	public Jugador registrarResultado(boolean resultado) {
		Jugador ganador;
		if (resultado) ganador=getAdivina();
		else ganador=getPropone();
			
		ganador.sumarVictoria();
		partidasJugadas++;
		return ganador;
	}
	
	public boolean haTerminado() {
		if(partidasJugadas >= TOTAL_PARTIDAS || jugadores[0].getVictorias() >= VICTORIAS_NECESARIAS || jugadores[1].getVictorias() >= VICTORIAS_NECESARIAS ) 
			return true;
		else 
			return false;
	}
	
	public Jugador getGanador() {
		if(!haTerminado()) return null;
		
		if(jugadores[0].getVictorias() > jugadores[1].getVictorias())
			return jugadores[0];
		else 
			return jugadores[1];
	}
	
	public String getMarcador() {
		return jugadores[0].getNombre() + " " + jugadores[0].getVictorias()
				+ " - " + jugadores[1].getVictorias() + " " +jugadores[1].getNombre();
	}
}
