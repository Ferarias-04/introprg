/* Fernanda Arias 28/10/2025 Activitat 12_04 Inicia amb vocal */

    public class IniciaVocal {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String paraula =  Entrada.readLine();
            if (paraula.isBlank()) {
                System.out.println("El text no té lletres");
            } 
            else {
            char primera = paraula.charAt(0);
            char minuscula = Character.toLowerCase(primera);
            
           if (minuscula == 'a') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal " + "'" + primera + "'");
            }
            else if (minuscula == 'e') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal " + "'" + primera + "'");
            }
           else if (minuscula == 'i') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal " + "'" + primera + "'"); 
            }
           else if (minuscula == 'o') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal " + "'" + primera + "'");
            }
           else if (minuscula == 'u') {
                System.out.println("\"" + paraula + "\"" + " " + "inicia amb la vocal " + "'" + primera + "'");
            }    
           else {
            System.out.println("\"" + paraula + "\"" + " no inicia amb vocal");
           }    
                
                        
        }
    }
 }
