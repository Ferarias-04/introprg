/*Fernanda Arias 9/1/2026, activitat 15_14 farem un programa que demani un text i retorni les lletres que el formen del revés separades per comes. Al main cridarem a un mòdul que s'encarregui de fer que les lletres surtin de la manera que demana l'enunciat.*/

    public class TextReves {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            mostraReves(text);
        }
        public static void mostraReves(String text) {
        
            boolean primer = true;
            
            for (int i = text.length() -1; i >= 0; i--) {
                if (!primer) {
                    System.out.print(", ");
                }
                System.out.print(text.charAt(i));
                primer = false;
            }
            System.out.println();
        }
    }
