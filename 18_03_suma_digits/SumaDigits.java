/*Fernanda Arias 23/2/2026 - Programa que suma els dígits d'un text usant recursivitat*/
public class SumaDigits {
    public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        int nombres = sumaDigits(text);
        System.out.println(nombres);
    }

    // retorna la suma dels dígits que conté el text
    public static int sumaDigits(String text) {
        // cas base: text buit, la suma és 0
        if (text.isEmpty()) {
            return 0;
        }

        // tracta pas actual: mirem si el primer caràcter és un dígit
        char primer = text.charAt(0);
        int actual = 0;
        if (Character.isDigit(primer)) {
            actual = primer - '0';  // convertim el caràcter dígit al seu valor enter
        }

        // tracta pas recursiu: processem la resta del text
        String restaText = text.substring(1);

        // composa resultat: sumem el valor actual amb la suma recursiva de la resta
        return actual + sumaDigits(restaText);
    }
}
