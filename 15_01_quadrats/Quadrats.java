/* Fernanda Arias 3/1/2026, activitat 15_01 farem un programa que farà el nombre de quadarats que s'indiqui per terminal. Si el numero es 0 o negatiu no dibuixarà res.*/

    public class Quadrats {
        public static void main(String[] args) {
        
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
