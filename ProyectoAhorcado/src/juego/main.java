package juego;
import java.util.*;

public class main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        juego juego = new juego();

        while (!juego.hayGanadorFinal()) {
            int Jugadordef = juego.getIdDefinidor();
            int Jugadoradv = 1 - Jugadordef;

            System.out.println("\n========================================");
            System.out.println("   PARTIDA #" + juego.getNumeroPartida());
            System.out.println("   " + juego.obtenerMarcador());
            System.out.println("========================================");
            
            System.out.println("JUGADOR " + (Jugadordef + 1) + ": Introduce la palabra secreta (solo letras):");
            String secreta = sc.nextLine();
            
            while (!esPalabraValida(secreta)) {
                System.out.println(">>> Error: La palabra contiene números, símbolos o espacios.");
                System.out.println("Introduce una palabra válida:");
                secreta = sc.nextLine();
            }

            for (int i = 0; i < 50; i++) System.out.println();

            Partida partida = new Partida(secreta);

            while (!partida.haTerminado()) {
                System.out.println("\n----------------------------------------");
                System.out.println("TURNO DE ADIVINAR: JUGADOR " + (Jugadoradv + 1));
                System.out.println("Palabra: " + partida.getEstadoVisual());
                
                int erroresActuales = partida.getFallos();
                System.out.println("Errores cometidos: " + erroresActuales + " | Intentos restantes: " + (6 - erroresActuales));
                
                System.out.print("Introduce una letra: ");
                String input = sc.nextLine();
                
                if (!input.isEmpty()) {
                    char letraIntroducida = input.charAt(0);
                    partida.intentarLetra(letraIntroducida);
                }
            }

            System.out.println("\n--- RESULTADO DE LA PARTIDA ---");
            if (partida.esVictoria()) {
                System.out.println("¡Victoria! El Jugador " + (Jugadoradv + 1) + " ha adivinado la palabra.");
            } else {
                System.out.println("¡Derrota! Se han agotado los 6 intentos.");
                System.out.println("La palabra era: " + partida.getRevelarPalabra());
            }

            juego.Resultadosjuego(partida.esVictoria());
            
            System.out.println("\nMARCADOR ACTUALIZADO: " + juego.obtenerMarcador());
            
            if (!juego.hayGanadorFinal()) {
                System.out.println("Presiona ENTER para la siguiente partida...");
                sc.nextLine();
            }
        }

        System.out.println("\n****************************************");
        System.out.println("        FINAL PARTIDA");
        System.out.println("   " + juego.obtenerMarcador());
        System.out.println("****************************************");
    }
    
    public static boolean esPalabraValida(String palabra) {
        if (palabra == null || palabra.trim().isEmpty()) return false;
        for (char c : palabra.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }
}