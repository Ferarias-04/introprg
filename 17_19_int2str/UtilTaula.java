/* Fernanda Arias 23/2/2026 - Biblioteca d'utilitats per manipular taules de caràcters i enters */
public class UtilTaula {

    public static char[][] substitueix(char[][] taula, char inici, char fi) {
        int files = taula.length;
        int cols = taula[0].length;
        char[][] resultat = new char[files][cols];
        for (int i = 0; i < files; i++) {
            for (int j = 0; j < cols; j++) {
                if (taula[i][j] == inici) {
                    resultat[i][j] = fi;
                } else {
                    resultat[i][j] = taula[i][j];
                }
            }
        }
        return resultat;
    }

    public static void inicialitzaTaula(int[][] taula, int valor) {
        for (int i = 0; i < taula.length; i++) {
            for (int j = 0; j < taula[0].length; j++) {
                taula[i][j] = valor;
            }
        }
    }

    public static String formatNum(int num) {
        String s = "" + num;
        String resultat = "";
        for (int i = s.length(); i < 10; i++) {
            resultat += " ";
        }
        resultat += s;
        return resultat;
    }

    public static String taulaToString(int[][] taula) {
    String resultat = "";
    for (int i = 0; i < taula.length; i++) {
        for (int j = 0; j < taula[i].length; j++) {
            if (j == 0) {
                resultat += "" + taula[i][j];  // primer element sense espais
            } else {
                resultat += formatNum(taula[i][j]);
            }
        }
        resultat += "\n";
    }
    return resultat;
}
}
