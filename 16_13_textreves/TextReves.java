/*Fernanda Arias 26/01/2026 activitat 16_13 farem una nova versió d'un programa, en aquesta ocasió la sortida saltarà els espais de l'entrada per fer més elegant el resultat.*/


    public class TextReves {
        public static void main(String[] args) {

        System.out.println("Text?");
        String text = Entrada.readLine();

        String invertit = UtilString.inverteix(text);
        String resultat = UtilString.cometeja(invertit);

        System.out.println(resultat);
    }
}

