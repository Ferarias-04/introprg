/*Fernanda Arias 6/01/2026, activitat 15_10 farem un programa que mitjançant una paraula faci un triangle de lletres utilitzant mòduls.*/

    public class TriangleLletres {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        dibuixaTriangle(text);
        }
        public static void dibuixaTriangle(String text) {
            
            for (int linia = 0; linia < text.length(); linia++) {
                dibuixaLinia(text, linia);
            }
        }
        public static void dibuixaLinia(String text, int linia) {
            
            for (int i = 0; i <= linia; i++) {
                if (i > 0) {
                    System.out.print(", ");
                }
                System.out.print(text.charAt(i));
            }
            System.out.println();
        }
    }
