/* Fernanda Arias 27/10/2025 Activitat 12_03 Informe d'un caràcter*/

    public class InformeCaracter {
        public static void main(String[] args) {
        
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        if (text.isEmpty()) {
            System.out.println("Error");
        } else {
        
            System.out.println("Posició?");
            //String posStr = Entrada.readLine();
            
            int posicio = Integer.parseInt(Entrada.readLine());
            if (posicio < 0) {
            System.out.println("Fora de rang");
            } else {
            
            char caracter = text.charAt(posicio);
             
           /*  if (text.isEmpty()) {
                return;
            }
             /*if (posStr.isEmpty()) {
                return;
            }*/

            System.out.println("Character.getName('" + caracter + "'): " + Character.getName(caracter));
            System.out.println("Character.isDigit('" + caracter + "'): " + Character.isDigit(caracter));
            System.out.println("Character.isJavaIdentifierStart('" + caracter + "'): " + Character.isJavaIdentifierStart(caracter));
            System.out.println("Character.isJavaIdentifierPart('" + caracter + "'): " + Character.isJavaIdentifierPart(caracter));
            System.out.println("Character.isLetter('" + caracter + "'): " + Character.isLetter(caracter));
            System.out.println("Character.isLowerCase('" + caracter + "'): " + Character.isLowerCase(caracter));
            System.out.println("Character.isUpperCase('" + caracter + "'): " + Character.isUpperCase(caracter));
            System.out.println("Character.isWhitespace('" + caracter + "'): " + Character.isWhitespace(caracter));
            System.out.println("Character.toLowerCase('" + caracter + "'): " + Character.toLowerCase(caracter));
            System.out.println("Character.toUpperCase('" + caracter + "'): " + Character.toUpperCase(caracter));
  
 }
  }
    }
}

        
        
        
        
        
        
        
        
        
        
      /*  System.out.printf("Character.getName('%c'):%s\n", caracter, text);
        System.out.printf("Character.isDigit('%d'):%s\n", posicio, text);
        System.out.printf("Character.isJavaIdentifierStart('%d'):%s\n", posicio, text);
        System.out.printf("Character.isJavaIdentifierPart('%d'):%s\n", posicio, text);
        System.out.printf("Character.isLetter('%s'):\n", text);
        System.out.printf("Character.isLowerCase('%s'):\n", text);
        System.out.printf("Character.isUpperCase('%s'):\n", text);
        System.out.printf("Character.isWhitespace('%c'):%s\n", caracter, text);
        System.out.printf("Character.toLowerCase('%c'):%s\n", caracter, text);
        System.out.printf("Character.toUpperCase('%c'):%s\n", caracter, text);
     */
            
        
    
