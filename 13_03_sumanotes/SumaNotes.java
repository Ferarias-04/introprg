/* Fernanda Arias 3/11/2025 Activitat 13_03 Sumarem notes que han obtingut els alumnes*/

    public class SumaNotes {
        public static void main(String[] args) {
        int suma = 0;
        int nota;

        System.out.println("Introdueix una nota");
        nota = Integer.parseInt(Entrada.readLine());

        while (nota >= 0 && nota <= 100) {
            suma = suma + nota;

            System.out.println("Introdueix una nota");
            nota = Integer.parseInt(Entrada.readLine());
        }

        System.out.println("La suma de les notes vàlides és " + suma);
    }
}

