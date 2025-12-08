/* Fernanda Arias 8/11/2025 activitat 14_30 farem un programa que vagi demanant text fins que un no contingui el darrer caràcter del text anterior. El primer text és acceptat sempre a menys que estigui buit.*/

    public class ConteDarrer {
        public static void main(String[] args) {
        
        System.out.println("Introdueix texts (enter sol per finalitzar)");
        String text = Entrada.readLine();
        
        // primer text
        if (text.isEmpty()) {
            System.out.println("Adéu");
            return;
        }

        // obtenir l’última lletra del primer text
        int pos = text.length() - 1;
        while (pos >= 0 && !Character.isLetter(text.charAt(pos))) {
            pos--;
        }
        if (pos < 0) { // si no hi ha cap lletra
            System.out.println("Adéu");
            return;
        }
        char ultim = text.charAt(pos);
        
        while (true) {
            text = Entrada.readLine();
            
            // si es buit posem adéu
            if (text.isEmpty()) {
                System.out.println("Adéu");
                return;
            }
            
            boolean trobat = false;
            
            // cercar si el text conté la lletra 'ultim' (ignorant majúscules)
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
            
            // si tot està bé imprimir bé
            System.out.println("bé");
            
            // actualitzar l’última lletra del nou text
            pos = text.length() - 1;
            while (pos >= 0 && !Character.isLetter(text.charAt(pos))) {
                pos--;
            }
            if (pos < 0) {
                System.out.println("Adéu");
                return;
            }
            ultim = text.charAt(pos);
        }
    }
}

