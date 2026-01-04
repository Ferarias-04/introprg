/*Fernanda Arias 4/01/2026, activitat 15_04 farem un programa que vagi demanant text fins que rebi un de buit, en aquest cas el programa finalitzarà. Si introdueixen per terminal la paraula "dibuixa quadrat" o "dibuixa rectangle", el lloro dibuixarà la figura, en altre cas, només repetirà la paraula introduida.*/

    public class LloroQuadrat {
        public static void main(String[] args) {
            System.out.println("El lloro espera paraula:");
            String paraula = Entrada.readLine();           
            
            while (!paraula.isBlank()) {
                
                if (paraula.equals("dibuixa quadrat")) {
                    dibuixaQuadrat();
                } else if (paraula.equals("dibuixa rectangle")) {
                    dibuixaRectangle();
                } else {                  
                    System.out.println("El lloro repeteix: " + paraula);
                }                
                System.out.println("El lloro espera paraula:");
                paraula = Entrada.readLine();
            }
            System.out.println("Adéu");
        }
        public static void dibuixaQuadrat() {           
                for (int linia = 0; linia < 5; linia++) {
                    dibuixaLinia();
                }            
        }
        public static void dibuixaLinia() {
            for (int columna = 0; columna < 5; columna++) {
                System.out.print(" X");
            }
            System.out.println();
        }
        public static void dibuixaRectangle() {
            for (int linia=0; linia < 5; linia++) {
                dibuixaLiniaRectangle();
            }
        }
        public static void dibuixaLiniaRectangle() {
            for (int columna = 0; columna < 10; columna++) {
                System.out.print(" X");
            }
            System.out.println();
        }
    }

