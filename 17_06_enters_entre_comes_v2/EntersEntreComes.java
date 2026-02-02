/*Fernanda Arias 2/2/2026 activitat 17_06, una nova versió del programa anterior amb algunes modificacions.*/

    public class EntersEntreComes {
        public static void main(String[] args) {

        int[] numeros = new int[5];

        // Llegim els 5 valors
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Valor " + (i + 1) + "?");
            numeros[i] = Integer.parseInt(Entrada.readLine());
        }

        // Mostrem els valors separats per comes
        System.out.print(numeros[0]);
        for (int i = 1; i < numeros.length; i++) {
            System.out.print(", " + numeros[i]);
        }
        System.out.println();
    }
}

