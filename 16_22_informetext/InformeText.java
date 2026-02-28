/*Fernanda Arias 23/2/2026 - Programa que mostra estadístiques d'un text: lletres, vocals, dígits i altres caràcters*/
public class InformeText {
    public static void main(String[] args) {

        // demanem el text a l'usuari
        System.out.println("Text?");
        String text = Entrada.readLine();

        // si el text és buit, no podem fer l'informe
        if (text.isBlank()) {
            System.out.println("Cadena buida");
            return;
        }

        // calculem totes les estadístiques usant les funcions de UtilString
        int totalCaracters = text.length();
        int lletresMajuscules = UtilString.numLletresMajuscules(text);
        int lletresMinuscules = UtilString.numLletresMinuscules(text);
        int totalLletres = UtilString.numLletres(text);
        int vocalsMajuscules = UtilString.numVocalsMajuscules(text);
        int vocalsMinuscules = UtilString.numVocalsMinuscules(text);
        int totalVocals = vocalsMajuscules + vocalsMinuscules;
        int digits = UtilString.numDigits(text);
        int altres = totalCaracters - totalLletres - digits;

        // mostrem el títol de l'informe
        System.out.println("Informe");
        System.out.println("=======");

        // mostrem cada estadística amb el seu percentatge respecte el total
        System.out.printf("lletres en majúscules: %d (%.2f%%)%n",
                lletresMajuscules, 100.0 * lletresMajuscules / totalCaracters);
        System.out.printf("lletres en minúscules: %d (%.2f%%)%n",
                lletresMinuscules, 100.0 * lletresMinuscules / totalCaracters);
        System.out.printf("total lletres: %d (%.2f%%)%n",
                totalLletres, 100.0 * totalLletres / totalCaracters);
        System.out.printf("vocals en majúscules: %d (%.2f%%)%n",
                vocalsMajuscules, 100.0 * vocalsMajuscules / totalCaracters);
        System.out.printf("vocals en minúscules: %d (%.2f%%)%n",
                vocalsMinuscules, 100.0 * vocalsMinuscules / totalCaracters);
        System.out.printf("total vocals: %d (%.2f%%)%n",
                totalVocals, 100.0 * totalVocals / totalCaracters);
        System.out.printf("digits: %d (%.2f%%)%n",
                digits, 100.0 * digits / totalCaracters);
        System.out.printf("altres caràcters: %d (%.2f%%)%n",
                altres, 100.0 * altres / totalCaracters);

        // el total de caràcters no té percentatge ja que és sempre el 100%
        System.out.printf("total caràcters: %d%n", totalCaracters);
    }
}
