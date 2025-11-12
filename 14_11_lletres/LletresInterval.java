/* Fernanda Arias 12/11/2025 Activitat 14_11 Lletres dins d'un interval, farem un programa que mostrarà un interval de lletres.*/

  public class LletresInterval {
    public static void main(String[] args) {
        System.out.println("lletra?");
        String text = Entrada.readLine();

        if (text.length() != 1) {
            System.out.println("ERROR: cal especificar una única lletra.");
        } else {
            char lletra = text.charAt(0);

            // Validar que sea A-Z o a-z
            if (!((lletra >= 'a' && lletra <= 'z') || (lletra >= 'A' && lletra <= 'Z'))) {
                System.out.println("ERROR: '!' no és una lletra vàlida.");
            } else {
                System.out.println("quantes?");
                int quantes = Integer.parseInt(Entrada.readLine());

                if (quantes < 1) {
                    System.out.println("ERROR: '!' no és una lletra vàlida.");
                } else {
                    // Imprimir exactamente quantes letras, envolviendo tras Z/z
                    for (int i = 0; i < quantes; i = i + 1) {
                        char c = (char)(lletra + i);

                        if (Character.isUpperCase(lletra)) {
                            if (c > 'Z') c = (char)('A' + (c - 'Z' - 1));
                        } else {
                            if (c > 'z') c = (char)('a' + (c - 'z' - 1));
                        }

                        System.out.print(c);
                    }
                    System.out.println(); // salto final
                }
            }
        }
    }
}

