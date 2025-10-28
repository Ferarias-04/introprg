/* Fernanda Arias 28/10/2025 Activitat 12_04 Inicia amb vocal */

    public class IniciaVocal {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String paraula =  Entrada.readLine();
            char primera = Character.toLowerCase(paraula.charAt(0));
            if (paraula.isBlank()) {
                System.out.println("El text no té lletres");
            }
           else if (paraula.charAt(0) == 'a' || paraula.charAt(0) == 'A') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal 'a'");
            }
            else if (paraula.charAt(0) == 'e' || paraula.charAt(0) == 'E') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal 'e'");
            }
           else if (paraula.charAt(0) == 'i' || paraula.charAt(0) == 'I') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal 'i'"); 
            }
           else if (paraula.charAt(0) == 'o'|| paraula.charAt(0) == 'O') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal 'o'");
            }
           else if (paraula.charAt(0) == 'u' || paraula.charAt(0) == 'U') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal 'u'");
            }        
                
          
          
          
          
          
          
      
      
      
          /*  if (paraula.startsWith(vocals)) {
                System.out.println("\"" + paraula + "\"" + "inicia amb la vocal" + "'" + vocals + "'");
            } */
                        
        }
    }
