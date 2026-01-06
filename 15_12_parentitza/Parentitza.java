/*Fernanda Arias 6/01/2026, activitat 15_12 farem un programa que posi parèntesi a la paraula introduida per terminal lletra per lletra utilitzant mòduls.*/

    public class Parentitza {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            parentitza(text);
        }
        public static void parentitza(String text) {
        
            for (int posicio = 0; posicio <= text.length() -1; posicio++) {
                char caracter = text.charAt(posicio);
                if (Character.isLetter(caracter)) {
                    System.out.print("(" + text.charAt(posicio) + ")");
                } else {
                    System.out.print(caracter);
                }
            }
            System.out.println();
        }
    }
