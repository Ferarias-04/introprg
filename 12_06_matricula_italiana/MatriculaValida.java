/* Fernanda Arias 31/10/2025 Activitat 12_06 Matrícules italianes */

    public class MatriculaValida {
        public static void main(String[] args) {
        System.out.println("Introduïu una matrícula:");
        String matricula = Entrada.readLine();

        //Comprovar si la matrícula està buida
        if (matricula.isEmpty()) {
            System.out.println("Error: no s'ha introduït cap matrícula");
        }
        //Comprovar si la longitud és exactament 7
        else if (matricula.length() != 7) {
            System.out.println("No és una matrícula italiana vàlida");
        }
        //Si passa les comprovacions anteriors, validem el format de la matrícula
        else {
            
            char lletra1 = matricula.charAt(0);
            char lletra2 = matricula.charAt(1);
            char lletra6 = matricula.charAt(5);
            char lletra7 = matricula.charAt(6);

            if (Character.isUpperCase(lletra1) && lletra1 >= 'A' && lletra1 <= 'Z' &&
                !(lletra1 == 'I' || lletra1 == 'O' || lletra1 == 'Q' || lletra1 == 'U') &&
                Character.isUpperCase(lletra2) && lletra2 >= 'A' && lletra2 <= 'Z' &&
                !(lletra2 == 'I' || lletra2 == 'O' || lletra2 == 'Q' || lletra2 == 'U') &&
                Character.isUpperCase(lletra6) && lletra6 >= 'A' && lletra6 <= 'Z' &&
                !(lletra6 == 'I' || lletra6 == 'O' || lletra6 == 'Q' || lletra6 == 'U') &&
                Character.isUpperCase(lletra7) && lletra7 >= 'A' && lletra7 <= 'Z' &&
                !(lletra7 == 'I' || lletra7 == 'O' || lletra7 == 'Q' || lletra7 == 'U')) {
                
                char num1 = matricula.charAt(2);
                char num2 = matricula.charAt(3);
                char num3 = matricula.charAt(4);

           if (Character.isDigit(num1) && Character.isDigit(num2) &&        Character.isDigit(num3)) {
                    System.out.println("És una matrícula italiana vàlida");
                } else {
                    System.out.println("No és una matrícula italiana vàlida");
                }
            } else {
                System.out.println("No és una matrícula italiana vàlida");
            }
        }
    }
}

