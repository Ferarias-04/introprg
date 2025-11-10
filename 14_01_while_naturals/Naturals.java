/* Fernanda Arias 10/11/2025 Activitat 14_01 Farem un programa que ens digui els numeors del 1 al 10 per la terminal.*/
       
   public class Naturals {
    public static void main(String[] args) {
       
        int num = Integer.parseInt(args[0]);

        if (num < 1) {
            System.out.println("Cap valor creixent entre 1 i " + num);
        } else {
            int contador = 1;
            while (contador <= num) {
                System.out.println(contador);
                contador = contador + 1;
            }
        }
    }
}


