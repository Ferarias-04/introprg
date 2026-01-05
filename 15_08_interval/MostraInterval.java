/*Fernanda Arias 5/01/2026, activitat 15_08 farem una nova versió d'un programa anterior, aquesta vegada implementant mòduls.*/

    public class MostraInterval {
        public static void main(String[] args) {
        
            System.out.println("text?");
            String text = Entrada.readLine();
            
            System.out.println("inici?");
            int inici = Integer.parseInt(Entrada.readLine());
            
             System.out.println("final?");
             int fi = Integer.parseInt(Entrada.readLine());
             
             mostraInterval(text, inici, fi);
        }
        public static void mostraInterval(String text, int inici, int fi) {
            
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
                for (int i = inici; i >= fi; i--) {
                    System.out.println(text.charAt(i));
                }
            }
        }
    }
