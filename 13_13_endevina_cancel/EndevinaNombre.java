/* Fernanda Arias 8/11/2025 Activitat 13_13, farem una nova versió del endevina nombre, utilitzant aquesta vegada .isEmpty() */

    public class EndevinaNombre {
        public static void main(String[] args) {
        int pensat = Integer.parseInt(args[0]);   
        boolean acabat = false;                  
        String entrada;
        int valor = 0;

        System.out.println("Ves introduint enters entre 1 i 100 fins que encertis el que jo he pensat");

        while (!acabat) {
            System.out.println("Introdueix un valor");
            entrada = Entrada.readLine();         

            if (entrada.isEmpty()) {
                System.out.println("Cancel·lat!");
                acabat = true;
            } else {
                valor = Integer.parseInt(entrada);

                if (valor < 1) {
                    System.out.println("Com a mínim 1");
                } else if (valor > 100) {
                    System.out.println("Com a màxim 100");
                } else if (valor < pensat) {
                    System.out.println("És més gran que " + valor);
                } else if (valor > pensat) {
                    System.out.println("És més petit que " + valor);
                } else { // valor == pensat
                    System.out.println("Has encertat!");
                    acabat = true;
                }
            }
        }
    }
}

