/* Fernanda Arias 8/11/2025 activitat 14_30 farem un programa que vagi demanant text fins que un no contingui el darrer caràcter del text anterior. El primer text és acceptat sempre a menys que estigui buit.*/

    public class ConteDarrer {
        public static void main(String[] args) {
        
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String text = Entrada.readLine();

        // Primer text
        if (text.isEmpty()) {
            System.out.println("Adéu");
            return;
        }

        // Trobar última lletra del primer text
        int pos = text.length() - 1;
        while (pos >= 0 && !Character.isLetter(text.charAt(pos))) pos--;

        if (pos < 0) {
            System.out.println("Adéu");
            return;
        }

        char ultim = text.charAt(pos);

        // llegir segon text abans d'entrar al bucle
        text = Entrada.readLine();

        while (true) {

            if (text.isEmpty()) {
                System.out.println("Adéu");
                return;
            }

            boolean trobat = false;

            // Cercar la lletra ultim
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                if (Character.toLowerCase(c) == Character.toLowerCase(ultim)) {
                    trobat = true;
                    break;
                }
            }

            if (!trobat) {
                System.out.println("Adéu");
                return;
            }

            // si tot bé imprimir bé
            System.out.println("bé");

            // Actualitzar ultim
            pos = text.length() - 1;
            while (pos >= 0 && !Character.isLetter(text.charAt(pos))) pos--;

            if (pos < 0) {
                System.out.println("Adéu");
                return;
            }

            ultim = text.charAt(pos);

            // llegir el seguent text
            text = Entrada.readLine();
        }
    }
}

