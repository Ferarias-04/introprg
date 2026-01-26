/*Fernanda Arias 26/01/2026 activitat 16_12 demanarem un text i mostrarà el mateix text amb les inicials de cada paraula majúscules i la resta en minuscules.*/


    public class Majusculitza {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        System.out.println(majusculitza(text));
    }

    public static String majusculitza(String text) {
        String resultat = "";
        boolean iniciParaula = true; // al principi, si hi ha lletra, serà inicial

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (Character.isLetter(c)) {
                if (iniciParaula) {
                    resultat = resultat + Character.toUpperCase(c);
                    iniciParaula = false;
                } else {
                    resultat = resultat + Character.toLowerCase(c);
                }
            } else {
                // no és lletra -> es manté i fa que la següent lletra sigui un inici de paraula
                resultat = resultat + c;
                iniciParaula = true;
            }
        }

        return resultat;
    }
}

