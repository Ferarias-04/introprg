/* Fernanda Arias 14/10/2025 Activitat 11_14_semafor. Crearem un ajundant per dir-nos que fer en cas de que el semafor estigui en vermell, groc o verd. */

    public class Semafor {
        public static void main(String[] args) {
        
        System.out.println("Color?");
        String color = Entrada.readLine();
        
        if (color.equals("groc")) {
            System.out.println("corre!");
        } else if (color.equals("vermell")) {
            System.out.println("espera");
        } else if (color.equals("verd")) {
            System.out.println("passa");
        } else {
            System.out.println("ves a l'oculista");
        }    
        
        
        
     }
  }
