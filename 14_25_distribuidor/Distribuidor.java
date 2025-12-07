/* Fernanda Arias 7/12/2025 farem un programa que implementara el lloro amb finalització una cadena buida.*/

  /*  public class Distribuidor {
        public static void main(String[] args) {
        
        System.out.println("Introduïu texts (INTRO per finalitzar)");
        String text = Entrada.readLine();
        //boolean hasTrobat = false;
        String vocalsTrobades = "";
        String consonantsTrobades = "";
        String nombresTrobats = "";
        String simbolsTrobats = "";
        
        while (!text.isEmpty()) {
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
           
            if (c == 'à' || c == 'a' || c == 'è'|| c == 'e' || c == 'é' || c == 'i' || c == 'ï' || c == 'ò' || c == 'o' || c == 'ó' || c == 'u' || c == 'ú' || c == 'ü' ) {
                boolean jaExisteix = false;
                for (int k = 0; k < vocalsTrobades.length(); k++) {
                    if (vocalsTrobades.charAt(k) == c) {
                        jaExisteix = true;
                    }
                }

                // si no hi era, afegir-la
                if (!jaExisteix) {
                    vocalsTrobades = vocalsTrobades + c;
                }
            }

             else if (Character.isLetter(c) && c != 'à' && c != 'a' && c != 'è'&& c != 'e' && c != 'é' && c != 'i' && c != 'ï' && c != 'ò' && c != 'o' && c != 'ó' && c != 'u' && c != 'ú' && c != 'ü') {
            
                boolean jaExisteix = false;
                // comprovar si la consonant ja hi era
                for (int k = 0; k < consonantsTrobades.length(); k++) {
                    if (consonantsTrobades.charAt(k) == c) {
                        jaExisteix = true;
                    }
                }

                    // si no hi era, afegir-la
                    if (!jaExisteix) {
                        consonantsTrobades = consonantsTrobades + c;
               }     
        
            } else if (Character.isDigit(c)) {
                nombresTrobats = nombresTrobats + c;
            } else {
                if (!Character.isLetter(c) && !Character.isDigit(c) && c != ' ' ) {
                   simbolsTrobats = simbolsTrobats + c;
                }
            }
        }
        text = Entrada.readLine();
      }
        System.out.println("Vocals: " + vocalsTrobades.toUpperCase());
        System.out.println("Consonants: " + consonantsTrobades.toUpperCase());
        System.out.println("Nombres: " + nombresTrobats);
        System.out.println("Símbols: " + simbolsTrobats);
        }
    } */
    
    public class Distribuidor {
        public static void main(String[] args) {

        System.out.println("Introduïu texts (INTRO per finalitzar)");
        String text = Entrada.readLine();

        String vocalsTrobades = "";
        String consonantsTrobades = "";
        String nombresTrobats = "";
        String simbolsTrobats = "";

        while (!text.isEmpty()) {

            for (int i = 0; i < text.length(); i++) {

                // Convertir sempre a minúscula (evita duplicats B/b)
                char c = Character.toLowerCase(text.charAt(i));
                // VOCALS
                if (c == 'à' || c == 'a' || c == 'è' || c == 'e' || c == 'é' ||
                    c == 'i' || c == 'ï' || c == 'ò' || c == 'o' || c == 'ó' ||
                    c == 'u' || c == 'ú' || c == 'ü') {

                    boolean jaExisteix = false;

                    for (int k = 0; k < vocalsTrobades.length(); k++) {
                        if (vocalsTrobades.charAt(k) == c) {
                            jaExisteix = true;
                        }
                    }

                    if (!jaExisteix) {
                        vocalsTrobades = vocalsTrobades + c;
                    }
                }

                // CONSONANT
                else if (Character.isLetter(c)) {

                    boolean esVocal =
                        (c == 'à' || c == 'a' || c == 'è' || c == 'e' || c == 'é' ||
                         c == 'i' || c == 'ï' || c == 'ò' || c == 'o' || c == 'ó' ||
                         c == 'u' || c == 'ú' || c == 'ü');

                    if (!esVocal) {

                        boolean jaExisteix = false;

                        for (int k = 0; k < consonantsTrobades.length(); k++) {
                            if (consonantsTrobades.charAt(k) == c) {
                                jaExisteix = true;
                            }
                        }

                        if (!jaExisteix) {
                            consonantsTrobades = consonantsTrobades + c;
                        }
                    }
                }


                // NOMBRES
                else if (Character.isDigit(c)) {

                    boolean jaExisteix = false;

                    for (int k = 0; k < nombresTrobats.length(); k++) {
                        if (nombresTrobats.charAt(k) == c) {
                            jaExisteix = true;
                        }
                    }

                    if (!jaExisteix) {
                        nombresTrobats = nombresTrobats + c;
                    }
                }

                // SÍMBOLS
                else {
                    if (c != ' ') {

                        boolean jaExisteix = false;

                        for (int k = 0; k < simbolsTrobats.length(); k++) {
                            if (simbolsTrobats.charAt(k) == c) {
                                jaExisteix = true;
                            }
                        }

                        if (!jaExisteix) {
                            simbolsTrobats = simbolsTrobats + c;
                        }
                    }
                }
            }

            text = Entrada.readLine();  // Llegir nova línia
        }

        System.out.println("Vocals: " + vocalsTrobades.toUpperCase());
        System.out.println("Consonants: " + consonantsTrobades.toUpperCase());
        System.out.println("Nombres: " + nombresTrobats);
        System.out.println("Símbols: " + simbolsTrobats);
    }
}

