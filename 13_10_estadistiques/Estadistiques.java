/* Fernanda Arias 4/11/2025 Activitat 13_10 Estadístiques, mitjançant una serie d'entrades de dades farem estadístiques averiguant així el valor màxim, mínim i la mitjana d'aquests.*/

    public class Estadistiques {
        public static void main(String[] args) {
        int valor;
        int maxim = 0;
        int minim = 0;
        int suma = 0;
        int comptador = 0;

        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());

        while (valor >= 0) {
            
            suma = suma + valor;
            comptador = comptador + 1;

            if (comptador == 1) {
              
                maxim = valor;
                minim = valor;
            } else {
                if (valor > maxim) {
                    maxim = valor;
                }
                if (valor < minim) {
                    minim = valor;
                }
            }

            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }

        if (comptador > 0) {
            double mitjana = (double) suma / comptador;
            System.out.println("El mínim és: " + minim);
            System.out.println("La mitjana és: " + mitjana);
            System.out.println("El màxim és: " + maxim);
        } else {
            System.out.println("Cap valor vàlid introduït");
        }
    }
}

