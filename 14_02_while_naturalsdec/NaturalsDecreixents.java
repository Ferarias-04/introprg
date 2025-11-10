/* Fernanda Arias 10/11/2025 Activitat 14_02, farem el mateix programa que l'anterior però aquesta vegada farem que vagi decreixent. */

    public class NaturalsDecreixents {
        public static void main(String[] args) {
        int num = Integer.parseInt(args[0]);

        if (num < 1) {
            System.out.println("Cap valor decreixent entre " + num + " i 1");
        } else {
            int contador = num;
            while (contador >= 1) {
                System.out.println(contador);
                contador = contador - 1;
            }
        }
    }
}


