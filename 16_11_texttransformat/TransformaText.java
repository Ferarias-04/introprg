/*Fernanda Arias 26/01/2026 activitat 16_11 el programa demana un text i genera una nova versió transformada caràcter a caràcter. Les vocals catalanes es mostren en minúscules, les altres lletres en majúscules, els nombres entre parèntesis i la resta de caràcters (excepte els espais) s’eliminen.*/

    public class TransformaText {
        public static void main(String[] args) {
        System.out.println("Text?");
        String text = Entrada.readLine();
        System.out.println(transformaText(text));
    }

    public static String transformaText(String text) {
        String resultat = "";

        boolean enNumero = false;
        String numero = "";

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            //si es dígito, lo acumulamos
            if (Character.isDigit(c)) {
                numero = numero + c;
                enNumero = true;
            } else {
                //si veníamos de un número, aquí se termina (por /, !, letra, espacio)
                if (enNumero) {
                    resultat = resultat + "(" + numero + ")";
                    numero = "";
                    enNumero = false;
                }

                //espacios se mantienen
                if (Character.isWhitespace(c)) {
                    resultat = resultat + c;

                //letras: vocal -> minúscula, no vocal -> mayúscula
                } else if (Character.isLetter(c)) {
                    char minus = Character.toLowerCase(c);

                    if (UtilString.esVocal(minus)) {
                        resultat = resultat + minus; // vocal catalana en minúscula
                    } else {
                        resultat = resultat + Character.toUpperCase(c); // consonante en mayúscula
                    }
                }
                //resto de caracteres (/, ., !, ', etc.) desaparecen
            }
        }

        //si acaba en número, cerramos y.... FIN
        if (enNumero) {
            resultat = resultat + "(" + numero + ")";
        }

        return resultat;
    }
}


