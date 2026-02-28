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
    public static String cadenaContinua(String text, int nombre) {
    String resultat = "";
    for (int i = 0; i < nombre; i++) {
        resultat += text.charAt(i % text.length());
    }
    return resultat;
}
    public static String intervalString(String text, int inici, int fi) {
    if (inici < 0) inici = 0;
    if (inici > text.length() - 1) inici = text.length() - 1;
    if (fi < 0) fi = 0;
    if (fi > text.length() - 1) fi = text.length() - 1;

    String resultat = "";
    if (inici <= fi) {
        for (int i = inici; i <= fi; i++) {
            resultat += text.charAt(i);
        }
    } else {
        for (int i = inici; i >= fi; i--) {
            resultat += text.charAt(i);
        }
    }
    return resultat;
}
    public static int numDigits(String text) {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        if (Character.isDigit(text.charAt(i))) count++;
    }
    return count;
}

    public static int numVocalsMajuscules(String text) {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (Character.isUpperCase(c) && esVocal(Character.toLowerCase(c))) count++;
    }
    return count;
}

    public static int numVocalsMinuscules(String text) {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (Character.isLowerCase(c) && esVocal(c)) count++;
    }
    return count;
}

    public static int numLletresMajuscules(String text) {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        if (Character.isUpperCase(text.charAt(i))) count++;
    }
    return count;
}

    public static int numLletresMinuscules(String text) {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        if (Character.isLowerCase(text.charAt(i))) count++;
    }
    return count;
}

    public static int numLletres(String text) {
    int count = 0;
    for (int i = 0; i < text.length(); i++) {
        if (Character.isLetter(text.charAt(i))) count++;
    }
    return count;
}


    }
