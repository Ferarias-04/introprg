/* Fernanda Arias 4/11/2025 Activitat 13_08 Troba el màxim */

    public class TrobaMaxim {
        public static void main(String[] args) {
        
        int valor;
        int maxim = 0;
        
         System.out.println("Introdueix un valor");
         valor = Integer.parseInt(Entrada.readLine());
        
         while (valor >= 0) {
            if (valor > maxim) {
                maxim = valor;
         }
          System.out.println("Introdueix un valor");
          valor = Integer.parseInt(Entrada.readLine());
       }
         System.out.println("El màxim és " + maxim);
        
        
        
        
        }
    }
    
    
  


