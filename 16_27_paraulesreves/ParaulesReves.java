/*Fernanda Arias 23/2/2026 - Programa que inverteix l'ordre de les lletres de cada paraula mantenint majúscules i minúscules*/
public class ParaulesReves {

    // inverteix l'ordre de les lletres dins de cada paraula, mantenint els altres caràcters
    public static String inverteixParaules(String text) {
        String resultat = "";
        String paraula = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                paraula += c;
            } else {
                for (int j = paraula.length() - 1; j >= 0; j--) {
                    resultat += paraula.charAt(j);
                }
                paraula = "";
                resultat += c;
            }
        }
        for (int j = paraula.length() - 1; j >= 0; j--) {
            resultat += paraula.charAt(j);
        }
        return resultat;
    }

    // copia el patró de majúscules/minúscules del model al text
    public static String copiaCas(String text, String model) {
        String resultat = "";
        int indexModel = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                while (indexModel < model.length() && !Character.isLetter(model.charAt(indexModel))) {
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
                    resultat += c;
                }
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

        // invertim les paraules i copiem el patró de majúscules/minúscules
        String invertit = inverteixParaules(text);
        String resultat = copiaCas(invertit, text);

        System.out.println(resultat);
    }
}
