/* Fernanda Arias 3/11/2025 Activitat 13_04 Veiem el nombre de parells que s'han introduit.*/

    public class QuantsParells {
        public static void main(String[] args) {
        int num;
        int parells = 0;

        System.out.println("Introdueix un número");
        num = Integer.parseInt(Entrada.readLine());

        while (num >= 0) {
            
            if (num % 2 == 0) {
                parells = parells + 1;
            }
            
            System.out.println("Introdueix un número");
            num = Integer.parseInt(Entrada.readLine());
        }

        System.out.println("S'han introduït " + parells + " valors parells");
    }
}

