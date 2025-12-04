/* Fernanda Arias 3/12/2025 farem un programa que demani un text i mostri les lletres del text introduit entre parèntesis.*/

    public class Parentitza {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        
        for (int posicio = 0; posicio <= text.length() -1; posicio++) {
            char e = text.charAt(posicio);
            if (Character.isLetter(e)) {
                  System.out.print("(" + text.charAt(posicio) + ")");  
            }
           else {
              System.out.print(e);
           }
        }
            System.out.println();
        }
    }
    
    
   
