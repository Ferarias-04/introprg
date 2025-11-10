/* Fernanda Arias 10/11/2025 Activitat 14_01 Farem un programa que ens digui els numeors del 1 al 10 per la terminal.*/

    public class Naturals {
        public static void main(String[] args) {
        
        
        String numIntroduit = args[0];
        int numero = 1;
        
        while (!numIntroduit.isBlank()) {
        int numeroIntroduit = Integer.parseInt(numIntroduit);
      
            if (numero <= numeroIntroduit) {
            
             System.out.println(numero);
        numero = numero + 1;
            
            }
        
        
        }
            
        
        
        
        }
    }
