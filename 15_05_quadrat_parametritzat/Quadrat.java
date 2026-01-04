/*Fernanda Arias 4/01/2026, activitat 15_05 farem un programa que esperi un valor enter positiu en args[0] i mostri un quadrat de " X" amb el costat indicat pel valor rebut.*/

    public class Quadrat {
        public static void main(String[] args) {
        
           int costat = Integer.parseInt(args[0]);
           
           if (costat < 1) {
                return;
           }
                dibuixaQuadrat(costat);
        }
        public static void dibuixaQuadrat(int costat) {
            for (int i = 0; i < costat; i++) {
                dibuixaLinia(costat);
            }
        }
        public static void dibuixaLinia(int columnes) {
            for (int columna = 0; columna < columnes; columna++) {
                System.out.print(" X");
            }
            System.out.println();
        }
    }
