/*Fernanda Arias 3/01/2026, activitat 15_03 farem una nova versió de l'anterior programa dels Quadrats, però aquesta vegada afegint més mòduls al mòdul ja definit dibuixaQuadrats().*/

    public class Quadrats {
        public static void main(String[] args) {
            dibuixaQuadrats();
        }
        
        //dibuixa un quadrat de 5x5
        public static void dibuixaQuadrats() {
            System.out.println("Quants?");
            int num = Integer.parseInt(Entrada.readLine());
            
            if (num <= 0) {
                return;
            } else {
                for (int q = 0; q < num; q++) {
                    dibuixaQuadrat();
                    System.out.println();
                }
                
            }
        }
        
        public static void dibuixaQuadrat() {
            for (int linia = 0; linia < 5; linia++) {
                dibuixaLinia();
            }
        }
        
        public static void dibuixaLinia() {
            for (int columna = 0; columna < 5; columna++) {
                //dibuixa element de la linia
                System.out.print(" X");
            }
            //dibuixa salt de linia
            System.out.println();
        }
        
    }
