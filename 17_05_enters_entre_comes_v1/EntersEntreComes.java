/*Fernanda Arias 2/2/2026 activitat 17_05*/
/* Mostra tres enters separats per comes (guardats dins un array) */
public class EntersEntreComes {
    public static void main(String[] args) {
        int[] numeros;
        numeros = new int[3];
        numeros[0] = 1;
        numeros[1] = 2;
        numeros[2] = 3;

        System.out.print(numeros[0]);
        for (int i = 1; i < numeros.length; i++) {
            System.out.print(", " + numeros[i]);
        }
        System.out.println();
    }
}

