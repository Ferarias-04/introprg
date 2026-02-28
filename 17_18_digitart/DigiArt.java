/* Fernanda Arias 23/02/26, 17_17 - Programa que representa dígits (1, 2, 3) en format ASCII art i els substitueix per la seva xifra corresponent */

public class DigitArt {
    public static char[][] construeix1() {
        return new char[][] {
            {'·', '·', '·', '·', '·'},
            {'·', 'X', 'X', '·', '·'},
            {'·', '·', 'X', '·', '·'},
            {'·', '·', 'X', '·', '·'},
            {'·', '·', 'X', '·', '·'},
            {'·', 'X', 'X', 'X', '·'},
            {'·', '·', '·', '·', '·'}
        };
    }

    public static char[][] construeix2() {
        return new char[][] {
            {'·', '·', '·', '·', '·', '·'},
            {'·', 'X', 'X', 'X', 'X', '·'},
            {'·', '·', '·', '·', 'X', '·'},
            {'·', 'X', 'X', 'X', 'X', '·'},
            {'·', 'X', '·', '·', '·', '·'},
            {'·', 'X', 'X', 'X', 'X', '·'},
            {'·', '·', '·', '·', '·', '·'},
        };
    }

    public static char[][] construeix3() {
        return new char[][] {
            {'·', '·', '·', '·', '·', '·'},
            {'·', 'X', 'X', 'X', 'X', '·'},
            {'·', '·', '·', '·', 'X', '·'},
            {'·', 'X', 'X', 'X', 'X', '·'},
            {'·', '·', '·', '·', 'X', '·'},
            {'·', 'X', 'X', 'X', 'X', '·'},
            {'·', '·', '·', '·', '·', '·'},
        };
    }

    public static void mostraResultat(char[][] origen, char[][] resultat) {
        for (int i = 0; i < origen.length; i++) {
            // mostra fila origen
            for (int j = 0; j < origen[i].length; j++) {
                System.out.print(origen[i][j]);
            }
            System.out.print(" -> ");
            // mostra fila resultat
            for (int j = 0; j < resultat[i].length; j++) {
                System.out.print(resultat[i][j]);
            }
            System.out.println();
        }
    }

    public static void processaCaracter(char ch) {
        char[][] origen;
        switch (ch) {
            case '1': origen = construeix1(); break;
            case '2': origen = construeix2(); break;
            case '3': origen = construeix3(); break;
            default: return;
        }
        char[][] desti = UtilTaula.substitueix(origen, 'X', ch);
        mostraResultat(origen, desti);
        System.out.println();
    }

    public static void processaArgument(String arg) {
        for (int i = 0; i < arg.length(); i++) {
            processaCaracter(arg.charAt(i));
        }
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Cal indicar com a mínim un argument.");
            return;
        }
        for (String arg : args) {
            processaArgument(arg);
        }
    }
}
