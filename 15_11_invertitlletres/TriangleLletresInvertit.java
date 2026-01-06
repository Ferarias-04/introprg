/*Fernanda Arias 6/01/2026, activitat 15_11 farem un programa que mitjançant una paraula faci un triangle de lletres invertit utilitzant mòduls.*/

    public class TriangleLletresInvertit {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        dibuixaTriangleInvertit(text);
        }
        public static void dibuixaTriangleInvertit(String text) {
        
            for (int linia = 0; linia < text.length(); linia++) {
                dibuixaLiniaInvertida(text, linia);
            }
        }
        public static void dibuixaLiniaInvertida(String text, int linia) {
            
            int comptador = 0;
            
            for (int i = text.length() -1 -linia; i >= 0; i--) {
                if (comptador > 0) {
                    System.out.print(", ");
                }
                System.out.print(text.charAt(i));
                comptador++;
            }
            System.out.println();
        }
    }
