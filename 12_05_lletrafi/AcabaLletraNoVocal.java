/* Fernanda Arias 29/10/2025 Activitat 12_05 Acaba amb lletra no vocal*/

    public class AcabaLletraNoVocal {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String paraula = Entrada.readLine();
             if (paraula.isBlank()) {
                System.out.println("El text no té lletres");
            } 
            else {
            char ultima = paraula.charAt(paraula.length() -1);
            char minuscula = Character.toLowerCase(ultima);
            if (!Character.isLetter(ultima) || minuscula == 'a' || minuscula == 'e' || minuscula == 'i' || minuscula == 'o' || minuscula == 'u') {
                System.out.println("\"" + paraula + "\"" + " " + "no finalitza amb lletra no vocal");
            } else {
                System.out.println("\"" + paraula + "\"" + " " + "finalitza amb la lletra no vocal" + " " + "'"+ ultima + "'");
            }
                   
        }
    }
 }
