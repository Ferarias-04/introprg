/* Fernanda Arias 4/11/2025 Activitat 13_09 Farem un programa que et digui la nota mitjana dels valors introduits.*/

    public class Mitjana {
        public static void main(String[] args) {
        int suma = 0;
        int comptador = 0;
        int nota;

        System.out.println("Introdueix un valor");
        nota = Integer.parseInt(Entrada.readLine());

        while (nota >= 0 && nota <= 100) {
            suma = suma + nota;
            comptador = comptador + 1;

            System.out.println("Introdueix un valor");
            nota = Integer.parseInt(Entrada.readLine());
        }

        if (comptador > 0) {
            double mitjana = (double) suma / comptador;
            System.out.println("La mitjana de les notes vàlides és " + mitjana);
        } else {
            System.out.println("Cap nota vàlida introduïda");
        }
    }
}

