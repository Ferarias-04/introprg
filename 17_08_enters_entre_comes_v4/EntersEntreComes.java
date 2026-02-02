/*Fernanda Arias 2/2/2026 activitat 17_08, una nova versió del programa anterior amb algunes modificacions.*/

    public class EntersEntreComes {
        public static void main(String[] args) {

        int quants = demanaEnter("Quants?");

        if (quants <= 0) {
            System.out.println("Res a fer");
            return;
        }

        char sep = demanaSeparador();

        int[] numeros = new int[quants];
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = demanaEnter("Valor " + (i + 1) + "?");
        }

        System.out.println(UtilString.entreComes(numeros, sep));
    }

    public static int demanaEnter(String missatge) {
        System.out.println(missatge);
        String text = Entrada.readLine();

        while (!UtilString.esEnter(text)) {
            System.out.println("Per favor, un valor enter");
            text = Entrada.readLine();
        }

        return Integer.parseInt(text);
    }

    public static char demanaSeparador() {
        System.out.println("Separador?");
        String text = Entrada.readLine();

        if (text.length() == 0) {
            return ',';
        }
        return text.charAt(0);
    }
}

