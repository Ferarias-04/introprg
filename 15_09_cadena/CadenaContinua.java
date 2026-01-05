/*Fernanda Arias 5/01/2026, activitat 15_09 farem una nova versió d'un programa anterior, aquesta vegada implementant mòduls.*/

    public class CadenaContinua {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            
            if (text.isBlank()) {
                System.out.println("ERROR: el text no conté caràcters no blancs");
            } else {
                System.out.println("Nombre?");
                int nombre = Integer.parseInt(Entrada.readLine());
                
                mostraCadenaContinua(text, nombre);
            }
        }
        public static void mostraCadenaContinua(String text, int nombre) {
            
            if (nombre < 1) {
                return;
            }
            for (int i = 0; i < nombre; i++) {
                System.out.println(text.charAt(i % text.length()));
            }
        }
    }
