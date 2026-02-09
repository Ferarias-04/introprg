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
        public static String entreComes(int[] valors, char separador) {
        if (valors.length == 0) {
            return "";
        }

        String resultat = "" + valors[0];
        for (int i = 1; i < valors.length; i++) {
            resultat = resultat + separador + " " + valors[i];
        }
        return resultat;
    }
    public static boolean esEnter(String text) {
    if (text == null || text.length() == 0) {
        return false;
    }

    int i = 0;

    // Acceptem signe + o -
    if (text.charAt(0) == '-' || text.charAt(0) == '+') {
        if (text.length() == 1) {
            return false; // només "+" o "-" no és enter
        }
        i = 1;
    }

    while (i < text.length()) {
        char c = text.charAt(i);
        if (c < '0' || c > '9') {
            return false;
        }
        i++;
    }

    return true;
    }
    public static String normalitzaBlancs(String text) {
        String resultat = "";

        boolean dinsParaula = false;
        boolean pendentEspai = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isWhitespace(c)) {
                if (dinsParaula) {
                    pendentEspai = true;
                }
            } else {
                if (pendentEspai) {
                    resultat = resultat + " ";
                    pendentEspai = false;
                }
                resultat = resultat + c;
                dinsParaula = true;
            }
        }

        return resultat;
        }
    
        public static String treuBlancsLaterals(String text) {
        int inici = 0;
        int fi = text.length() - 1;

        // Treu blancs del principi
        while (inici <= fi && Character.isWhitespace(text.charAt(inici))) {
            inici++;
        }

        // Treu blancs del final
        while (fi >= inici && Character.isWhitespace(text.charAt(fi))) {
            fi--;
        }

        // Si tot era blanc o cadena buida
        if (inici > fi) {
            return "";
        }

        String resultat = "";
        for (int i = inici; i <= fi; i++) {
            resultat = resultat + text.charAt(i);
        }
        return resultat;
    }

  }
