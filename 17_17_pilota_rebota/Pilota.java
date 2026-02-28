/*Fernanda Arias 23/2/2026 activitat 17_17, farem un programa que mostrarà un pilota en "moviment"*/

public class Pilota {
    public static final int N_FILES = 9;
    public static final int N_COLS = 14;

    public static void netejaPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    public static void mostraCamp(char[][] camp) {
        for (int i=0; i<N_FILES; i++) {
            for (int j=0; j<N_COLS; j++) {
                System.out.print(camp[i][j]);
            }
            System.out.println();
        }
    }
    public static void netejaCamp(char[][] camp) {
        for (int i = 0; i < N_FILES; i++) {
            for (int j = 0; j < N_COLS; j++) {
                camp[i][j] = '·';
            }
        }
    }
    public static void netejaPosicio(char[][] camp, int[] posicio) {
        camp[obteFila(posicio)][obteCol(posicio)] = '·';
    }
    public static void posicionaPilota(char[][] camp, int[] posicio) {
        camp[obteFila(posicio)][obteCol(posicio)] = 'O';
    }

    public static int obteFila(int[] posicio) {
        return posicio[0];
    }
    public static int obteCol(int[] posicio) {
        return posicio[1];
    }
    public static int obteIncrFila(int[] increment) {
        return increment[0];
    }
    public static int obteIncrCol(int[] increment) {
        return increment[1];
    }

    public static void canviaPosicio(int[] posicio, int novaFila, int novaCol) {
        posicio[0] = novaFila;
        posicio[1] = novaCol;
    }
    public static void canviaIncrement(int[] increment, int nouIncFila, int nouIncCol) {
        increment[0] = nouIncFila;
        increment[1] = nouIncCol;
    }
    public static void seguentPosicio(int[] posicio, int[] increment) {
        int fila = obteFila(posicio);
        int col = obteCol(posicio);
        int incFila = obteIncrFila(increment);
        int incCol = obteIncrCol(increment);

        // actualitza la fila
        fila = fila + incFila;
        if (fila < 0) {
            fila = 1;
            incFila = 1;
        } else if (fila > N_FILES - 1) {
            fila = N_FILES - 2;
            incFila = -1;
        }

        // actualitza la columna
        col = col + incCol;
        if (col < 0) {
            col = 1;
            incCol = 1;
        } else if (col > N_COLS - 1) {
            col = N_COLS - 2;
            incCol = -1;
        }

        // actualitza la posició i l'increment
        canviaPosicio(posicio, fila, col);
        canviaIncrement(increment, incFila, incCol);
    }

    public static void main(String[] args) {
        char[][] camp = new char[N_FILES][N_COLS];
        netejaCamp(camp);

        int[] posicio = new int[2];
        canviaPosicio(posicio, 0, 0);

        int[] increment = new int[2];
        canviaIncrement(increment, 1, 1);

        do {
            posicionaPilota(camp, posicio);
            netejaPantalla();
            mostraCamp(camp);
            netejaPosicio(camp, posicio);
            seguentPosicio(posicio, increment);
            System.out.printf("%nEnter per continuar");
        } while (Entrada.readLine().isEmpty());
    }
}
