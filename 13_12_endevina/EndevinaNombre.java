/* Fernanda Arias 4/11/2025 Activitat 13_12 EndevinaNombre, l'usuari haurà de endevinar el nombre amb ajuda de pistes de la terminal.*/

    public class EndevinaNombre {
        public static void main(String[] args) {
        int pensat = Integer.parseInt(args[0]);
        int valor;

        System.out.println("Ves introduint enters entre 1 i 100 fins que encertis el que jo he pensat");

        System.out.println("Introdueix un valor");
        valor = Integer.parseInt(Entrada.readLine());

        while (valor != pensat) {
            if (valor < 1) {
                System.out.println("Com a mínim 1");
            } else if (valor > 100) {
                System.out.println("Com a màxim 100");
            } else if (valor < pensat) {
                System.out.println("És més gran que " + valor);
            } else if (valor > pensat) {
                System.out.println("És més petit que " + valor);
            }

            System.out.println("Introdueix un valor");
            valor = Integer.parseInt(Entrada.readLine());
        }

        System.out.println("Has encertat!");
    }
}

