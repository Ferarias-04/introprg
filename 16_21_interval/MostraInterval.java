/*Fernanda Arias 23/2/2026 - Nova versió modular de MostraInterval amb control d'errors i UtilString*/
public class MostraInterval {
    public static void main(String[] args) {

        System.out.println("text?");
        String text = Entrada.readLine();

        if (text.isBlank()) {
            System.out.println("ERROR: cadena buida");
            return;
        }

        System.out.println("inici?");
        String iniciStr = Entrada.readLine();
        if (!UtilString.esEnter(iniciStr)) {
            System.out.println("ERROR: \"" + iniciStr + "\" no és un enter vàlid");
            return;
        }

        System.out.println("final?");
        String fiStr = Entrada.readLine();
        if (!UtilString.esEnter(fiStr)) {
            System.out.println("ERROR: \"" + fiStr + "\" no és un enter vàlid");
            return;
        }

        int inici = Integer.parseInt(iniciStr);
        int fi = Integer.parseInt(fiStr);

        System.out.println(UtilString.intervalString(text, inici, fi));
    }
}
