/* Fernanda Arias 18/11/2025 Activitat 14_14, farem un programa que fagi una escala d'asteriscs.*/

    public class Asteriscs {
        public static void main(String[] args) {
        
        int numero = Integer.parseInt(args[0]);
        char caracter = '*';
            for (int fila = 1; fila <= numero; fila++) {
                for (int columna = 1; columna <= fila; columna++) {
                    System.out.print(" " + caracter);
            }
            System.out.println();
       }
    }
 }
