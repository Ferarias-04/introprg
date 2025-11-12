/* Fernanda Arias 12/11/2025 Activitat 14_11 Lletres dins d'un interval, farem un programa que mostrarà un interval de lletres.*/

  public class LletresInterval {
    public static void main(String[] args) {
        System.out.println("lletra?");
        String text = Entrada.readLine();

        // Comprovem que només tingui un caràcter
        if (text.length() != 1) {
            System.out.println("ERROR: cal especificar una única lletra.");
        } else {
            char lletra = text.charAt(0);

            // Comprovem que sigui una lletra entre a-z o A-Z
            if (!((lletra >= 'a' && lletra <= 'z') || (lletra >= 'A' && lletra <= 'Z'))) {
                System.out.println("ERROR: " + "'" + lletra + "'" + " no és una lletra vàlida.");
            } else {
                System.out.println("quantes?");
                int quantes = Integer.parseInt(Entrada.readLine());

                // Comprovem que el nombre sigui positiu
                if (quantes < 1) {
                    System.out.println("ERROR: una com a mínim");
                } else {
                    // Mostrem les lletres amb un for
                    for (int i = 0; i < quantes; i = i + 1) {
                        char c;
                        if (Character.isUpperCase(lletra)) {
                            // A-Z (majúscules)
                            c = (char)('A' + ((lletra - 'A' + i) % 26));
                        } else {
                            // a-z (minúscules)
                            c = (char)('a' + ((lletra - 'a' + i) % 26));
                        }
                        System.out.print(c);
                    }
                    System.out.println();
                }
            }
        }
    }
}

