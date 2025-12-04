/* Fernanda Arias 4/12/2025 Activitat 14-24 farem un programa on demanarem un text i mostrarem per la terminal les lletres que conté separades per una coma.*/

    public class NomesLletres {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        boolean primera = true;
        
        for (int i = 0; i < text.length(); i++) { 
            char p = text.charAt(i);
            if (Character.isLetter(p)) {
                if (primera) {
                   System.out.print(p); 
                   primera = false;
                } else {
                System.out.print(", ");
                System.out.print(p);
            }
                
            } 
        }
        System.out.println();
    }  
 }
