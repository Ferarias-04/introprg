/*Fernanda Arias 3/01/2025, activitat 15_02 aquest programa fa el mateix que l'anterior, dibuixa tants quadrats com numeros introduits per terminal, si és 0 o negatiu termina. La novetat es que començarem a fer servir els mòduls poc a poc.*/

    public class Quadrats {
        public static void main(String[] args) {
            dibuixaQuadrats();
        }
        
        public static void dibuixaQuadrats() {
            System.out.println("Quants?");
            int num = Integer.parseInt(Entrada.readLine());
        
            //condició
            if (num <= 0) {
                return;
            } else {
            //dibuixa tants quadrats com introduits
            for (int q = 0; q < num; q++) {
            
            
            //dibuixa quadrat
            for (int linia = 0; linia < 5; linia++) {
                //dibuixa linia
                for (int columna = 0; columna < 5; columna++) {
                    //dibuixa element de la linia
                    System.out.print(" X");
                }
                //dibuixa salt de linia
                System.out.println();
            }
            //linia en blanc entre quadrats
            System.out.println();
           }
        }
        }
    }
