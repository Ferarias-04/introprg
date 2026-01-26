/*Fernanda Arias 21/01/2026, activitat 16_11 demanarem un text i mostrarà la versó transformada segons l'enunciat demani.*/

    public class TransformaText {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            System.out.println(transformaText(text));
        }
        public static String transformaText(String text) {
            
            String resultat = "";
            String numero = "";
            boolean enNumero = false;
            
            for (int i = 0; i < text.length(); i++)
        }
    }
    
    
    
    /*

    public static String transformaText(String text) {

        String resultat = "";
        String numero = "";
        boolean enNumero = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isDigit(c)) {
                numero = numero + c;
                enNumero = true;
            } else {

                if (enNumero) {
                    if (Character.isLetter(c) || c == ' ') {
                        resultat = resultat + "(" + numero + ")";
                        numero = "";
                        enNumero = false;
                        // seguimos procesando c normalmente
                    } else {
                        // símbolo (/, ., !, etc.) → desaparece
                        continue;
                    }
                }

                if (c == ' ') {
                    resultat = resultat + c;
                } else if (Character.isLetter(c)) {
                    char minus = Character.toLowerCase(c);
                    if (UtilString.esVocal(minus)) {
                        resultat = resultat + minus;
                    } else {
                        resultat = resultat + Character.toUpperCase(c);
                    }
                }
            }
        }

        // Si el texto acaba con un número
        if (enNumero) {
            resultat = resultat + "(" + numero + ")";
        }

        return resultat;
    }
}

