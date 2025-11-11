/* Fernanda Arias 11/11/2025 Activitat 14_06 farem una nova versió del programa 14_04 Naturals decreixents, aquesta vegada utilitzant for com a bucle.*/

    public class NaturalsDecreixents {
        public static void main(String[] args) {
        
        int num = Integer.parseInt(args[0]);
        
        if (num < 1) {
            System.out.println("Cap valor decreixent entre " + num + " i 1");
        } else {
            for (int contador = num; contador >= 1; contador = contador - 1) {
                System.out.println(contador);
            }
        }
        
        
        }
    }
