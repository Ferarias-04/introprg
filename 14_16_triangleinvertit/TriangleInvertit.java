/* Fernanda Arias 21/11/2025 Activitat 14_16, farem un programa que mostri un triangle invertit a partir del numero introduit per terminal. */

    public class TriangleInvertit {
        public static void main(String[] args) {
        
        System.out.println("Nombre?");
        int nombre = Integer.parseInt(Entrada.readLine());
        
        if (nombre <= 0 || nombre > 9) {
            System.out.println("Valor inadequat");
        } else {
            for (int fila = nombre; fila >= 1; fila--) {
                for (int columna = 1; columna <= fila; columna++) {
                    if (columna < fila) {
                    System.out.print(columna + " ,");
                    } else {
                        System.out.println(columna);
                    }  
            
           }
            System.out.println();
         }
       }     
    }
 }
 
 
