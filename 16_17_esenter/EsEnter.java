/* Fernanda Arias 9/2/26, activitat 16_17 Recuperem l'exercici que mostrava si una cadena contenia o no un valor enter i fem-ne la versió modular.
El programa EsEnter farà pràcticament el mateix que l'antic Enters, amb les següents diferències */

    public class EsEnter {
        public static void main(String[] args) {

        System.out.println("Introdueix els texts a analitzar:");

        while (true) {
            String text = Entrada.readLine();

            if (text == null) {
                System.out.println("Adéu");
                break;
            }
            if (text.equals("Adéu") || text.length() == 0) {
                System.out.println("Adéu");
                break;
            }

            String noEspais = UtilString.treuBlancsLaterals(text);

            boolean esEnter =
                    UtilString.esEnter(text) ||
                    UtilString.esEnter(noEspais);

            if (esEnter) {
                System.out.println("\"" + text + "\" és enter");
            } else {
                System.out.println("\"" + text + "\" no és enter");
            }
        }
    }
}

