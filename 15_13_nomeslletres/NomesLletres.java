/*Fernanda Arias 6/01/2026, activitat 15_13 farem una nova versió d'un programa (14_24)  utilitzant mòduls.*/

    public class NomesLletres {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            filtraLletres(text);
        }
        public static void filtraLletres(String text) {
        
            boolean primera = true;
            
            for (int i = 0; i < text.length(); i++) {
                char lletra = text.charAt(i);
                
                if (Character.isLetter(lletra)) {
                    if (primera) {
                        System.out.print(lletra);
                        primera = false;
                    
                } else {
                    System.out.print(", ");
                    System.out.print(lletra);
                }
            }
          }
            System.out.println();
        }
    }
