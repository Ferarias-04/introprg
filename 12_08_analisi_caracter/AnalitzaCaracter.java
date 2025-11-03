/* Fernanda Arias 3/11/2025 Activitat 12_08 Analitzem caracters i posicions. */

    public class AnalitzaCaracter {
        public static void main(String[] args) {
        
        System.out.println("Text?");
        String text = Entrada.readLine();
        
        if (text.isEmpty()) {
            System.out.println("Text buit");
        } else {
            System.out.println("Posició?");
            int posicio = Integer.parseInt(Entrada.readLine());
            
            /* per calcular la posició correcta dins del text*/
            int posicioCaracter = posicio % text.length();
            if (posicioCaracter < 0) {
                posicioCaracter = text.length() + posicioCaracter;
            }
            //Per obtindre el caracter corresponent
            char caracter = text.charAt(posicioCaracter);
            
            if (Character.isUpperCase(caracter)) {
                System.out.println("'" + caracter + "'" + " " + "éss una lletra majúscula");
            } else if (Character.isLowerCase(caracter)) {
                System.out.println("'" + caracter + "'" + " " + "és una lletra minuscula");
            } else if (Character.isDigit(caracter)) {
                System.out.println("'" + caracter + "'" + " " + "és un dígit");
            } else {
                System.out.println("'" + caracter + "'" + " " +"és un altre caràcter");
            }
           
           
           
           
           
           
           
           
           
           }
        
        }
    }
