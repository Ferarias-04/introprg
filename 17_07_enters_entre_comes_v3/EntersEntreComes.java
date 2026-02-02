/*Fernanda Arias 2/2/2026 activitat 17_07, una nova versió del programa anterior amb algunes modificacions.*/

    public class EntersEntreComes {
        public static void main(String[] args) {

        System.out.println("Quants?");
        int quantitat = Integer.parseInt(Entrada.readLine());

        if (quantitat <= 0) {
            System.out.println();
        } else {
            int[] numeros = new int[quantitat];

            for (int i = 0; i < numeros.length; i++) {
                System.out.println("Valor " + (i + 1) + "?");
                numeros[i] = Integer.parseInt(Entrada.readLine());
            }

            System.out.print(numeros[0]);
            for (int i = 1; i < numeros.length; i++) {
                System.out.print(", " + numeros[i]);
            }
            System.out.println();
        }
    }
}


