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
// elimina els espais del principi i del final, i redueix els espais interns a un sol espai
public static String normalitzaBlancs(String text) {
    String resultat = "";
    boolean espaiAnterior = true; // true per ignorar espais inicials
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (c == ' ') {
            if (!espaiAnterior) {
                resultat += c;
                espaiAnterior = true;
            }
        } else {
            resultat += c;
            espaiAnterior = false;
        }
    }
    // elimina l'espai final si n'hi ha
    if (resultat.length() > 0 && resultat.charAt(resultat.length() - 1) == ' ') {
        resultat = resultat.substring(0, resultat.length() - 1);
    }
    return resultat;
}

// normalitza un string: passa a minúscules i elimina accents catalans
public static String normalitzaText(String text) {
    String resultat = "";
    String accentuades = "àèéíïòóúüçÀÈÉÍÏÒÓÚÜÇ";
    String normals     = "aeeiioouucaeeiioounc";
    for (int i = 0; i < text.length(); i++) {
        char c = Character.toLowerCase(text.charAt(i));
        boolean trobat = false;
        for (int j = 0; j < accentuades.length(); j++) {
            if (c == Character.toLowerCase(accentuades.charAt(j))) {
                resultat += normals.charAt(j % (accentuades.length() / 2));
                trobat = true;
                break;
            }
        }
        if (!trobat) {
            resultat += c;
        }
    }
    return resultat;
}

// retorna cert quan text comença amb prefix, considerant si ha de ser o no estricte
public static boolean esPrefix(String prefix, String text, boolean estricte) {
    if (estricte) {
        if (prefix.length() > text.length()) return false;
        for (int i = 0; i < prefix.length(); i++) {
            if (prefix.charAt(i) != text.charAt(i)) return false;
        }
        return true;
    } else {
        String prefixNorm = normalitzaText(normalitzaBlancs(prefix));
        String textNorm = normalitzaText(normalitzaBlancs(text));
        if (prefixNorm.length() > textNorm.length()) return false;
        for (int i = 0; i < prefixNorm.length(); i++) {
            if (prefixNorm.charAt(i) != textNorm.charAt(i)) return false;
        }
        return true;
    }
}

// equival a esPrefix(prefix, text, true)
public static boolean esPrefix(String prefix, String text) {
    return esPrefix(prefix, text, true);
}
// retorna cert quan text finalitza amb sufix, considerant si ha de ser o no estricte
public static boolean esSufix(String sufix, String text, boolean estricte) {
    if (estricte) {
        // comparació estricta: el text ha d'acabar exactament amb el sufix
        if (sufix.length() > text.length()) return false;
        int offsetText = text.length() - sufix.length();
        for (int i = 0; i < sufix.length(); i++) {
            if (sufix.charAt(i) != text.charAt(offsetText + i)) return false;
        }
        return true;
    } else {
        // comparació laxa: ignorem espais extrems, majúscules/minúscules i accents
        String sufixNorm = normalitzaText(normalitzaBlancs(sufix));
        String textNorm = normalitzaText(normalitzaBlancs(text));
        if (sufixNorm.length() > textNorm.length()) return false;
        int offsetText = textNorm.length() - sufixNorm.length();
        for (int i = 0; i < sufixNorm.length(); i++) {
            if (sufixNorm.charAt(i) != textNorm.charAt(offsetText + i)) return false;
        }
        return true;
    }
}

// equival a esSufix(sufix, text, true)
public static boolean esSufix(String sufix, String text) {
    return esSufix(sufix, text, true);
}
// retorna cert quan text conté substring, considerant si ha de ser o no estricte
public static boolean esSubstring(String substring, String text, boolean estricte) {
    if (estricte) {
        // comparació estricta: busquem el substring exactament
        if (substring.length() > text.length()) return false;
        for (int i = 0; i <= text.length() - substring.length(); i++) {
            boolean coincideix = true;
            for (int j = 0; j < substring.length(); j++) {
                if (substring.charAt(j) != text.charAt(i + j)) {
                    coincideix = false;
                    break;
                }
            }
            if (coincideix) return true;
        }
        return false;
    } else {
        // comparació laxa: ignorem espais extrems, majúscules/minúscules i accents
        String substringNorm = normalitzaText(normalitzaBlancs(substring));
        String textNorm = normalitzaText(normalitzaBlancs(text));
        if (substringNorm.length() > textNorm.length()) return false;
        for (int i = 0; i <= textNorm.length() - substringNorm.length(); i++) {
            boolean coincideix = true;
            for (int j = 0; j < substringNorm.length(); j++) {
                if (substringNorm.charAt(j) != textNorm.charAt(i + j)) {
                    coincideix = false;
                    break;
                }
            }
            if (coincideix) return true;
        }
        return false;
    }
}

// equival a esSubstring(substring, text, true)
public static boolean esSubstring(String substring, String text) {
    return esSubstring(substring, text, true);
}


public static String copiaCas(String text, String model) {
    String resultat = "";
    int indexModel = 0;
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (Character.isLetter(c)) {
            // busquem la següent lletra amb cas (majúscula o minúscula) al model
            while (indexModel < model.length() && 
                   (!Character.isLetter(model.charAt(indexModel)) ||
                    (!Character.isUpperCase(model.charAt(indexModel)) && 
                     !Character.isLowerCase(model.charAt(indexModel))))) {
                indexModel++;
            }
            if (indexModel < model.length()) {
                if (Character.isUpperCase(model.charAt(indexModel))) {
                    resultat += Character.toUpperCase(c);
                } else {
                    resultat += Character.toLowerCase(c);
                }
                indexModel++;
            } else {
                // no hi ha més lletres amb cas al model, deixem tal com està
                resultat += c;
            }
        } else {
            resultat += c;
        }
    }
    return resultat;
}
// inverteix l'ordre de les lletres i dígits, mantenint els altres caràcters al seu lloc
public static String inverteixLletres(String text) {
    // primer creem un string només amb les lletres i dígits
    String lletresIdigits = "";
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (Character.isLetterOrDigit(c)) {
            lletresIdigits += c;
        }
    }

    // invertim aquest string
    String invertit = "";
    for (int i = lletresIdigits.length() - 1; i >= 0; i--) {
        invertit += lletresIdigits.charAt(i);
    }

    // reconstruïm el resultat substituint cada lletra/dígit pel de l'invertit
    String resultat = "";
    int indexInvertit = 0;
    for (int i = 0; i < text.length(); i++) {
        char c = text.charAt(i);
        if (Character.isLetterOrDigit(c)) {
            resultat += invertit.charAt(indexInvertit);
            indexInvertit++;
        } else {
            resultat += c;
        }
    }
    return resultat;
}

    }
