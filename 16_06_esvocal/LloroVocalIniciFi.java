/*Fernanda Arias 16/01/2026, farem una nova versió de diversos programes a més d'utilitzar biblioteques, activitat 16_06*/

    public class LloroVocalIniciFi {
        public static void main(String[] args) {
        
            int comptador = 0;
            boolean sortir = false;
            
            while (!sortir) {
                System.out.println("Text?");
                String text = Entrada.readLine();
                
                if (text.isBlank()) {
                    System.out.println();
                    System.out.println("Sortir?");
                    String resposta = Entrada.readLine();
                    
                    if (UtilitatsConfirmacio.respostaABoolean(resposta)) {
                        System.out.println("Adéu");
                        sortir = true;
                    } else {
                        System.out.println();
                    }
                } else {
                    char primer = Character.toLowerCase(text.charAt(0));
                    char ultim = Character.toLowerCase(text.charAt(text.length() -1));
                    
                    if (UtilString.esVocal(primer) || UtilString.esVocal(ultim)) {
                        comptador++;
                        System.out.println(" " + comptador + ": \"" + text + "\""); 
                    }
                }
            }
        }
    }
