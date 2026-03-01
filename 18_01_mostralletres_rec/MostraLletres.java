/*Fernanda Arias 23/2/2026 - Programa que mostra només les lletres d'un text usant recursivitat*/
public class MostraLletres {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        mostraLletres(text);
        System.out.println();   // un salt de línia final
    }

    // mostra només les lletres de text
    public static void mostraLletres(String text) {
        if (text.isEmpty()) {      // cas base: text buit, no hi ha res a mostrar
            return;
        }

        // hi ha al menys un caràcter. Comptem quantes lletres hi queden

        // considerem el primer caràcter
        char primer = text.charAt(0);
        if (Character.isLetter(primer)) {
            System.out.print(primer);
        }

        // considerem les lletres que conté la resta del text
        String restaText = text.substring(1);  // resta del text sense el primer caràcter
        mostraLletres(restaText);              // crida recursiva
    }
}
