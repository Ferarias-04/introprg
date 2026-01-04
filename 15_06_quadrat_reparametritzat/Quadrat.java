/*Fernanda Arias 4/01/2026, activitat 15_06 farem una nova versió del quadrat parametritzat. En aquesta ocasió, el programa serà capaç de mostrar un caràcter diferent de X a partir del que main() rebi a args[1]*/

    public class Quadrat {
        public static void main(String[] args) {
            
            int costat = Integer.parseInt(args[0]);
            
            if (costat < 1) {
                return;
            }
            
            char caracter = args[1].charAt(0);
            dibuixaQuadrat(costat, caracter);
        }
        public static void dibuixaQuadrat(int costat, char caracter) {
            for (int i = 0; i < costat; i++) {
                dibuixaLinia(costat, caracter);
            }
        }
        public static void dibuixaLinia(int costat, char caracter) {
            for (int columna = 0; columna < costat; columna++) {
                System.out.print(" "+caracter);
            }
            System.out.println();
        }
    }

