/* Fernanda Arias 19/11/2025 Activitat 14_15, farem un programa que demani un numero del 1 al 9 i fara un triangle amb el numeros que hi ha fins arribar al introduit, de manera inversa. */

    public class TriangleNombres {
        public static void main(String[] args) {
            
        System.out.println("Nombre?");
        int nombre = Integer.parseInt(Entrada.readLine());
        
        if (nombre <= 0 || nombre > 9) {
            System.out.println("Valor inadequat");
        } else {
         for (int fila = 1; fila <= nombre; fila++) {
                for (int columna = fila; columna >= 1; columna--) {
                    System.out.print(columna);
            }
            System.out.println();
       }
     }
   }
 }
