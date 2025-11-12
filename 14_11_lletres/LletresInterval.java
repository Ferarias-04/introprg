/* Fernanda Arias 12/11/2025 Activitat 14_11 Lletres dins d'un interval, farem un programa que mostrarà un interval de lletres.*/

  public class LletresInterval {
    public static void main(String[] args) {
        System.out.println("lletra?");
        String text = Entrada.readLine();

        // Comprovem que només tingui un caràcter
        if (text.length() != 1) {
            System.out.println("error");
        } else {
            char lletra = text.charAt(0);

            // Comprovem que sigui una lletra entre a-z o A-Z
            if (!((lletra >= 'a' && lletra <= 'z') || (lletra >= 'A' && lletra <= 'Z'))) {
                System.out.println("error");
            } else {
                System.out.println("quantes?");
                int quantes = Integer.parseInt(Entrada.readLine());

                // Comprovem que el nombre sigui positiu
                if (quantes < 1) {
                    System.out.println("error");
                } else {
                    // Mostrem les lletres amb for
                    for (int i = 0; i < quantes; i = i + 1) {
                        char seguent = (char) (lletra + i);

                        // Si passem de 'Z' o 'z', tornem a començar
                        if (Character.isUpperCase(lletra) && seguent > 'Z') {
                            seguent = (char) ('A' + (seguent - 'Z' - 1));
                        } else if (Character.isLowerCase(lletra) && seguent > 'z') {
                            seguent = (char) ('a' + (seguent - 'z' - 1));
                        }

                    }
                }
            }
        }
    }
}
