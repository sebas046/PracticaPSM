package juego;

import java.util.ArrayList;
import java.util.List;

public class Partida {
    
    private Palabra palabraSecreta;
    private int fallos;
    private static final int MAX_FALLOS = 6;
    private List<Character> letrasUsadas;
    
    public Partida(String palabra) {
        this.palabraSecreta = new Palabra(palabra);
        this.fallos = 0;
        this.letrasUsadas = new ArrayList<>();
    }
    
    public boolean intentarLetra(char letra) {
        if (!Character.isLetter(letra)) {
            System.out.println(">>> Error: No se permiten números ni símbolos. Introduce solo letras.");
            return false; 
        }
        letra = Character.toUpperCase(letra);
        if (letrasUsadas.contains(letra)) {
            System.out.println(">>> Ya has usado la letra '" + letra + "'.");
            return false;
        }
        letrasUsadas.add(letra);
        if (palabraSecreta.contieneLetra(letra)) {
            return true; 
        } else {
            fallos++;
            return false;
        }
    }
    
    public boolean haTerminado() {
        return palabraSecreta.PalabraCompleta() || fallos >= MAX_FALLOS;
    }
    
    public boolean esVictoria() {
        return palabraSecreta.PalabraCompleta();
    }
    
    public int getFallos() { 
        return fallos; 
    }
    
    public String getEstadoVisual() { 
        return palabraSecreta.getProgresoVisual(); 
    }

    public String getRevelarPalabra() { 
        return palabraSecreta.getTextoOriginal(); 
    }
}