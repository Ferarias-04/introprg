/*Fernanda Arias 5/01/2026, activitat 15_07 farem una nova versió d'un programa anterior, aquesta vegada implementant mòduls.*/

    public class AnalitzaCaracter {
        public static void main(String[] args) {
            
            System.out.println("Text?");
            String text = Entrada.readLine();
            
            if (text.isEmpty()) {
                System.out.println("Text buit");
            } else {
                System.out.println("Posició?");
                int posicio = Integer.parseInt(Entrada.readLine());
                
                //calcular posició correcta dins del text
                int posicioCaracter = posicio % text.length();
                if (posicioCaracter < 0) {
                    posicioCaracter = text.length() + posicioCaracter;
                }
                
                //extreure el caracter a analitzar
                char caracter = text.charAt(posicioCaracter);
                //declarem mòdul
                analitzaCaracter(caracter);
            }
        }
        public static void analitzaCaracter(char caracter) {
            if (Character.isUpperCase(caracter)) {
                System.out.println("'" + caracter + "'" + " és una lletra majúscula");
            } else if (Character.isLowerCase(caracter)) {
                System.out.println("'" + caracter + "'" + " és una lletra minúscula");
            } else if (Character.isDigit(caracter)) {
                System.out.println("'" + caracter + "'" + " és un dígit");
            } else {
                System.out.println("'" + caracter + "'" + " és una altra cosa");
            }
        }
    }
