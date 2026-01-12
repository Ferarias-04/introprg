/*Fernanda Arias 12/01/2026, activitat 16_03, farem una nova versió utilitzant mòduls d'un programa que ens donen al enunciat.*/

    public class MatriculaValida {
        public static void main(String[] args) {
        
            System.out.println("Introduïu una matrícula");
            String matricula = Entrada.readLine();
            
            if (matricula.isEmpty()) {
                System.out.println("Error: no s'ha introduït cap matrícula");
            } else if (matricula.length() != 7) {
                System.out.println("No és una matrícula italiana vàlida");
            } else {
                boolean valida = true;
                for (int i = 0; i < matricula.length(); i++) {
                    char c = matricula.charAt(i);
                    if (i == 0 || i == 1 || i == 5 || i == 6) {
                        if (!esLletraValidaPerMatriculaItaliana(c)) {
                            valida = false;
                        }
                    } else {
                        if (!Character.isDigit(c)) {
                            valida = false;
                        }
                    }
                }
                if (valida) {
                    System.out.println("És una matrícula italiana vàlida");
                } else {
                    System.out.println("No és una matrícula italiana vàlida");
                }
            }
        }
        public static boolean esLletraValidaPerMatriculaItaliana(char c) {
            if (!Character.isUpperCase(c)) return false;
            if (c < 'A' || c > 'Z') return false;
            if (c == 'I' || c == 'O' || c == 'Q' || c == 'U') return false;
            return true;
       }
    }
