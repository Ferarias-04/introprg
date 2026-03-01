/*Fernanda Arias 23/2/2026 - Programa que inverteix l'ordre de les lletres de cada paraula mantenint majúscules i minúscules*/
public class ParaulesReves {

    // inverteix l'ordre de les lletres dins de cada paraula, mantenint els altres caràcters
    public static String inverteixParaules(String text) {
        String resultat = "";
        String paraula = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                // acumulem la lletra a la paraula
                paraula += c;
            } else {
                // hem trobat un caràcter no lletra, invertim la paraula acumulada
                for (int j = paraula.length() - 1; j >= 0; j--) {
                    resultat += paraula.charAt(j);
                }
                paraula = "";
                resultat += c;
            }
        }
        // invertim l'última paraula si n'hi ha
        for (int j = paraula.length() - 1; j >= 0; j--) {
            resultat += paraula.charAt(j);
        }
        return resultat;
    }

    public static void main(String[] args) {

        // demanem el text a l'usuari
        System.out.println("Text?");
        String text = Entrada.readLine();

        // invertim les paraules i copiem el patró de majúscules/minúscules
        String invertit = inverteixParaules(text);
        String resultat = UtilString.copiaCas(invertit, text);

        System.out.println(resultat);
    }
}
