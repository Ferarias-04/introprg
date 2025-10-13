/* Fernanda Arias 13/10/2025 Exercici 11_13 Fem un programa que ens demana el preu i el que paga, depenent del valor sobren o falten diners. També hi ha el cas de que no sobra ni falta res. */

    public class Pagament {
        public static void main(String[] args) {
        
            System.out.println("Preu?");
            int preu = Integer.parseInt(Entrada.readLine());
            
            System.out.println("Paga?");
            int paga = Integer.parseInt(Entrada.readLine());
            
            if (preu < paga){
                System.out.println("Sobren" + " " + (paga - preu) + "€" );
            } else if (preu > paga) {
                System.out.println("Falten" + " " + (preu - paga) + "€");
            } else {
                System.out.println("No sobra ni falta res");
            }
      
      
      
      
      
      
      
      
      
      
      
      
      
      
      
        
        }
    
    }
    
