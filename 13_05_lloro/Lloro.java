/* Fernanda Arias 3/11/2025 Activitat 13_05 El Lloro */

    public class Lloro {
        public static void main(String[] args) {
        String paraula;

        System.out.println("El lloro espera paraula:");
        paraula = Entrada.readLine();

        
        while (!paraula.isBlank()) {
            System.out.println("El lloro repeteix: " + paraula);

            System.out.println("El lloro espera paraula:");
            paraula = Entrada.readLine();
        }

        System.out.println("Adéu");
    }
}

