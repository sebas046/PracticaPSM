package juego;

public class juego {
    private int partidaActual;
    private int idDefinidor = 0;
    private int[] puntos = {0, 0}; 
    
    public juego() {
        this.partidaActual = 1;
        this.idDefinidor = 0; 
    }
    
    public void Resultadosjuego(boolean aciertoPalabra) {
        int idAdivinador = 1 - idDefinidor; 

        if (aciertoPalabra) {
            puntos[idAdivinador]++; 
        } else {
            puntos[idDefinidor]++;   
        }

        idDefinidor = 1 - idDefinidor;
        partidaActual++;
    }

    public boolean hayGanadorFinal() {
        return puntos[0] == 3 || puntos[1] == 3;
    }

    public String obtenerMarcador() {
        return "J1: " + puntos[0] + " | J2: " + puntos[1];
    }

    public int getIdDefinidor() { return idDefinidor; }
    
    public int getNumeroPartida() { return partidaActual; }
}
