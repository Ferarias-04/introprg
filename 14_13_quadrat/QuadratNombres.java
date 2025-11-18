/* Fernanda Arias 18/11/2025 Activitat 14_13, farem un programa que faci un quadrat fins el número introduit per terminal. Com a mínim 1 i màxim 9. */

    public class QuadratNombres {
        public static void main(String[] args) {
        
        System.out.println("Valor final?");
        int numero = Integer.parseInt(Entrada.readLine());
        
        if (numero < 1 || numero > 9) {
            System.out.println("Valor inadequat.");
        } else {
            for (int fila = 1; fila <= numero; fila++) {
                for (int columna = 1; columna <= numero; columna++) {
                    System.out.print(" " + columna);
            }
            System.out.println();
        }
      }
    }
 }
