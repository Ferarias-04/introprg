/* Fernanda Arias 30/11/2025 Farem un programa que demani un numero i generi rombos.*/

    public class Rombos {
        public static void main(String[] args) {

        System.out.println("quants?");
        int quants = Integer.parseInt(Entrada.readLine());

        if (quants >= 1) {

            for (int r = 0; r < quants; r++) {

                //meitat superior
                for (int fila = 0; fila < 10; fila++) {

                    int primer = 9 - fila;

                    // punts esquerra
                    for (int i = 0; i < primer; i++) {
                        System.out.print(".");
                    }

                    // ascendent
                    for (int num = primer; num <= 9; num++) {
                        System.out.print(num);
                    }

                    // descendent
                    for (int num = 8; num >= primer; num--) {
                        System.out.print(num);
                    }

                    // punts dreta
                    for (int i = 0; i < primer; i++) {
                        System.out.print(".");
                    }

                    System.out.println();
                }

                // meitat inferior
                for (int fila = 1; fila < 10; fila++) {    // comença en 1 per no repetir la linea central

                    int primer = fila;

                    // punts esquerra
                    for (int i = 0; i < primer; i++) {
                        System.out.print(".");
                    }

                    // ascendent
                    for (int num = primer; num <= 9; num++) {
                        System.out.print(num);
                    }

                    // descendent
                    for (int num = 8; num >= primer; num--) {
                        System.out.print(num);
                    }

                    // punts dreta
                    for (int i = 0; i < primer; i++) {
                        System.out.print(".");
                    }

                    System.out.println();
                }
            }
        }
    }
}


