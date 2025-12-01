/* Fernanda Arias 1/12/2025 farem un programa que faci taules de multiplicar*/

    public class TaulaMultiplicar {
        public static void main(String[] args) {

        // llegim els valors dels arguments
        int ini1 = Integer.parseInt(args[0]);
        int fi1 = Integer.parseInt(args[1]);
        int ini2 = Integer.parseInt(args[2]);
        int fi2 = Integer.parseInt(args[3]);

        // si un valor inicial és més gran que el final, els intercanviem
        if (ini1 > fi1) {
            int temp = ini1;
            ini1 = fi1;
            fi1 = temp;
        }

        if (ini2 > fi2) {
            int temp = ini2;
            ini2 = fi2;
            fi2 = temp;
        }

        // generem les taules de multiplicar
        for (int i = ini1; i <= fi1; i++) {
            for (int j = ini2; j <= fi2; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
        }
    }
}

    
    
   /* public class TaulaMultiplicar {
        public static void main(String[] args) {
        
        System.out.println("Frase?");
        String frase = Entrada.readLine();
        
        boolean trobat = false;
        int index = 0;
        int mida = frase.length();
        
        while (index < mida && !trobat) {
            if (frase.charAt(index)== 'a') {
                trobat = true;
            }
            index++;
        }
        if (trobat) {
            System.out.println("Hi ha alguna 'a'");
        } else {
            System.out.println("No hi ha cap 'a'");
        }
        }
    }
    */
