/*Fernanda Arias 23/2/2026 - Programa que extreu els valors numèrics d'un text usant recursivitat*/
public class ExtreuNombres {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        String nombres = extreuNombres(text);
        System.out.println(nombres);
    }

    // extreu els nombres i els retorna concatenats
    public static String extreuNombres(String text) {
        // cas base: text buit, no hi ha res a extreure
        if (text.isEmpty()) {
            return "";
        }

        // tracta pas actual: mirem el primer caràcter
        char primer = text.charAt(0);
        String actual = "";
        if (Character.isDigit(primer)) {
            actual = "" + primer;
        }

        // tracta pas recursiu: processem la resta del text
        String restaText = text.substring(1);

        // composa resultat: unim el caràcter actual amb el resultat recursiu
        return actual + extreuNombres(restaText);
    }
}
