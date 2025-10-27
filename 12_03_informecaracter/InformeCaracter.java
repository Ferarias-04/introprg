/* Fernanda Arias 27/10/2025 Activitat 12_03 Informe d'un caràcter*/

    public class InformeCaracter {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        System.out.println("Posició?");
        int posicio = Integer.parseInt(Entrada.readLine());
        char caracter = text.charAt(posicio);
        
        System.out.printf("Character.getName('%c'):\n", caracter);
        System.out.printf("Character.isDigit('%d'):\n", posicio);
        System.out.printf("Character.isJavaIdentifierStart('%d'):\n", posicio);
        System.out.printf("Character.isJavaIdentifierPart('%d'):\n", posicio);
        System.out.printf("Character.isLetter('%s'):\n", text);
        System.out.printf("Character.isLowerCase('%s'):\n", text);
        System.out.printf("Character.isUpperCase('%s'):\n", text);
        System.out.printf("Character.isWhitespace('%c'):\n", caracter);
        System.out.printf("Character.toLowerCase('%c'):\n", caracter);
        System.out.printf("Character.toUpperCase('%c'):\n", caracter);
        
        }
    }
