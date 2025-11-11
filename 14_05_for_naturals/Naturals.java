/* Fernanda Arias 11/11/2025 Activitat 14_05, farem una nova versió del programa 14_01 Els primers Naturals. Aquesta vegada utilitzant el bucle for.*/

    public class Naturals {
        public static void main(String[] args) {
        
        int num = Integer.parseInt(args[0]);
        
        if (num < 1) {
            System.out.println("Cap valor creixent entre 1 i " + num);
        } else {
            
            for (int contador = 1; contador <= num; contador = contador + 1) {
                System.out.println(contador);
            }
        }
        
        
        }
    }
