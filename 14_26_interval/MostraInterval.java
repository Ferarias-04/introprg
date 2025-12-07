/* Fernanda Arias 7/12/2025 farem un programa on demanarem un text i dos numeros enters, mostrarà tots els caràcters que hi ha entre el primer i el segon, en l'ordre marcat per l'entrada.*/

    public class MostraInterval {
        public static void main(String[] args) {
        
        System.out.println("text?");
        String text = Entrada.readLine();
        System.out.println("inici?");
        int inici = Integer.parseInt(Entrada.readLine());
        System.out.println("final?");
        int fi = Integer.parseInt(Entrada.readLine());
        
        if (inici < 0) {
            inici = 0;
        }
        if (inici > text.length() -1) {
            inici = text.length() -1;
        }
        if (fi < 0) {
            fi = 0;
        }
        if (fi > text.length() -1) {
            fi = text.length() -1;
        }
        if (inici <= fi) {
            for (int i = inici; i <= fi; i++) {
                System.out.println(text.charAt(i));
            }
        } else {
            for (int j = inici; j >= fi; j--) {
                System.out.println(text.charAt(j));
            }
        }
     }
 }
    
    
    
    
    
    
