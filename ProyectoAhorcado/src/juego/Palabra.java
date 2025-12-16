package juego;

public class Palabra {
    
    private String palabraOriginal;
    private char[] Palabrasecreta;
    
    public Palabra(String palabra) {
        this.palabraOriginal = palabra.toUpperCase();
        this.Palabrasecreta = new char[palabra.length()];
        
        for (int i = 0; i < Palabrasecreta.length; i++) {
            Palabrasecreta[i] = '*';
        }
    }
        
    public boolean contieneLetra(char letra) {
        char letraMayus = Character.toUpperCase(letra);
        boolean acierto = false;
        
        for (int i = 0; i < palabraOriginal.length(); i++) {
            if (palabraOriginal.charAt(i) == letraMayus) {
                Palabrasecreta[i] = letraMayus;
                acierto = true;
            }
        }
        return acierto;
    }   
    
    public boolean PalabraCompleta() {
        for (char c : Palabrasecreta) {
            if (c == '*') return false; 
        }
        return true;
    }
    
    public String getPalabraoculta() {
        return String.valueOf(Palabrasecreta);
    }
    
    public String getProgresoVisual() {
        StringBuilder sb = new StringBuilder();
        for (char c : Palabrasecreta) {
            sb.append(c).append(" ");
        }
        return sb.toString();
    }

    public String getTextoOriginal() {
        return palabraOriginal;
    }
}
