/* Fernanda Arias 7/12/2025 Activitat 14_28 farem un programa que vagi demanant texts fins rebre la cadena buida, per cada text indicarà si correspon o no a un nombre enter escrit amb dígits.*/

    public class Enters {
        public static void main(String[] args) {
        
        System.out.println("Introdueix els texts a analitzar:");
        String text = Entrada.readLine();
        
        while (!text.isEmpty()) { 
            boolean esEnter = true;
            int iniciRevisio = 0;
            char primer = text.charAt(0);

             // primer caràcter
            if (primer == '+' || primer == '-') {
            if (text.length() == 1) {
                esEnter = false;
                } else {
                iniciRevisio = 1;
                }
                } else {
                if (!Character.isDigit(primer)) {
                    esEnter = false;
                    }
                }

                // revisar resta
                for (int i = iniciRevisio; i < text.length() && esEnter; i++) {
                    char c = text.charAt(i);
                    if (!Character.isDigit(c)) {
                        esEnter = false;
                        }
                }

                // mostrar resultat
                if (esEnter) {
                    System.out.println("\"" + text + "\" és enter");
                 } else {
                    System.out.println("\"" + text + "\" no és enter");
                 }

                text = Entrada.readLine();
                }

                System.out.println("Adéu");
        }
    }
