/* Fernanda Arias 14/10/2025 Activitat 11_15. Crearem un programa que digui el nombre de fills que tens i depenent del nombre que tingui sortirá un missatge o un altre. */

    public class Fills {
        public static void main(String[] args) {
        
            System.out.println("Quants fills tens?");
            int fills = Integer.parseInt(Entrada.readLine());
            
            if (fills < 0) {
                System.out.println("No pots tenir menys de 0 fills!");
            }   else if (fills == 0) {
                System.out.println("Tot el que t'has estalviat en bolquers!");
            }   else if (fills == 1) {
                System.out.println("Compte de no mimar-lo massa!");
            }   else if (fills > 1 && fills < 5) {
                System.out.println("No t'avorreixes a casa, eh?");
            }   else if (fills > 4) {
                System.out.println("Tu sí que fas país!");
            }
      
      
      
      
      
      
        }
    }
