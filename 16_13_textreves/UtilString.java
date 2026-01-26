/*Fernanda Arias 19/01/2026 activitat 16_09, en aquest arxiu es comproven diferents mòduls, com ara si es vocal, si son lletres, afegir espais..*/
    public class UtilString {
    
    //Retorna true si c és una vocal catalana en minúscula
        public static boolean esVocal(char c) {
            
            boolean vocal = false;
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vocal = true;
            } else if (c == 'à' || c == 'è' || c == 'é' || c == 'í' || c == 'ï') {
                vocal = true;
            } else if (c == 'ò' || c == 'ò' || c == 'ó' || c == 'ú' || c == 'ü') {
                vocal = true;
            }
            
            return vocal;
        }
        public static String nomesLletres(String text) {
            String resultat = "";
            
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                
                if (Character.isLetter(c)) {
                    resultat = resultat + c;
                }
            }
            return resultat;
        }
        public static String lletresSeparades(String text) {
            String resultat = "";
            boolean primera = true;
            
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                
                if (primera) {
                    resultat = resultat + c;
                    primera = false;
                } else {
                    resultat = resultat + ", " + c;
                }
            }
            return resultat;
        }
        public static String inverteix(String text) {
            String resultat = "";
            
            for (int i = text.length() -1; i >= 0; i--) {
                resultat = resultat + text.charAt(i);
            }
            
            return resultat;
        }
        public static String cometeja(String text) {
            String resultat = "";
            boolean primer = true;
            
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                
                if (c != ' ') {
                    if (!primer) {
                        resultat = resultat + ", ";
                    }
                    resultat = resultat +c;
                    primer = false;
                }
            }
            return resultat;
        }
    }   
