/* Fernanda Arias 23/11/2025 Activitat 14_17 Triangles, demanarem un numero i el que entrin per terminal serà el nombre de triangles que dibuixarem.*/
    
    public class Triangle {
        public static void main(String[] args) {

        System.out.println("quants?");
        int quants = Integer.parseInt(Entrada.readLine());

        // Si és menor que 1, no fem res més
        if (quants < 1) {
            // no cal posar return, simplement s'acaba el main
        } else {

            int maxim = 9;        // el dígit més gran
            int files = 10;       // nombre de files del triangle (0..9)

            // repetim el triangle tants cops com calgui
            for (int t = 0; t < quants; t++) {

                // recórrer cada fila del triangle
                for (int fila = 0; fila < files; fila++) {

                    int primer = maxim - fila;   // primer número que apareix a la fila

                    // punts de l'esquerra
                    for (int i = 0; i < primer; i++) {
                        System.out.print(".");
                    }

                    // part ascendent (primer .. 9)
                    for (int num = primer; num <= maxim; num++) {
                        System.out.print(num);
                    }

                    //part descendent (8 .. primer)
                    for (int num = maxim - 1; num >= primer; num--) {
                        System.out.print(num);
                    }

                    // punts de la dreta
                    for (int i = 0; i < primer; i++) {
                        System.out.print(".");
                    }

                    // salt de línia al final de cada fila
                    System.out.println();
                }
            }
        }
    }
}

//com a comentari extra he de dir que aquest exercici m'ha tornart una mica boja, m'ha costat bastant entendre alguns conceptes del for i la seva funció.

