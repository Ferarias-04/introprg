/* Fernanda Arias 11/11/2025 Activitat 14_07 farem una nova versió del programa 14_03 Naturals Parells, aquesta vegada utilitzant el bucle for.*/

    public class NaturalsParells {
        public static void main(String[] args) {
        
        int numero = Integer.parseInt(args[0]);
        if (numero <= 0) {
            System.out.println("Cap valor parell creixent entre 1 i " + numero);
        } else {
            for (int contador = 2; contador <= numero; contador = contador +2) {
                System.out.println(contador);
          
          
            }
        
         }
        
        
        }
    }
