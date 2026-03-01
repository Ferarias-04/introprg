/*Fernanda Arias 23/2/2026 - Programa que inverteix l'ordre de les lletres i dígits d'un text mantenint la resta de caràcters en el seu lloc*/
public class TextReves {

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

        // reconstruïm el resultat: quan trobem lletra o dígit agafem el següent de l'invertit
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

    public static void main(String[] args) {

        // demanem el text a l'usuari
        System.out.println("Text?");
        String text = Entrada.readLine();

        // invertim les lletres i dígits
        System.out.println(inverteixLletres(text));
    }
}
