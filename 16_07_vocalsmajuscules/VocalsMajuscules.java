/*Fernanda Arias 19/1/2026, activitat 16_07, farem un programa que demani un text i mostri totes les lletres en minuscules excepte vocals, que hauran de quedar en majuscules.*/

    public class VocalsMajuscules {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            text = text.toLowerCase();
            String resultat = majusculitzaVocals(text);
            System.out.println(resultat);
        }
        public static String majusculitzaVocals(String text) {
            String resultat = "";
            
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                
                if (UtilString.esVocal(c)) {
                    resultat = resultat + Character.toUpperCase(c);
                } else {
                    resultat = resultat + c;
                }
            }
            return resultat;
            
        }
    }
