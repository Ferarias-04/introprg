/* Fernanda Arias 7/12/2025 activitat 14_27 farem un programa on demanarem una paraula i un numero, si el numero es més gran que la paraula tornarà a començar, per als casos d'error prgtest ens indicarà el missatge corresponent.*/

    public class CadenaContinua {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        if (text.isBlank()) {
            System.out.println("ERROR: el text no conté caràcters no blancs");
        } else {
        System.out.println("Nombre?");
        int nombre = Integer.parseInt(Entrada.readLine());
        if (nombre < 1) {
        
        } else {
            for (int i = 0; i < nombre; i++) {
                System.out.println(text.charAt(i % text.length()));
            }
        }
        
        }
     }
  }
