/*
    Fernanda Arias 18/03/2026
    Crea ascensors en escala
*/
public class Ascensor {
    int pis = 0;

    public static boolean esEnter(String s) {
        if (s == null || s.length() == 0) return false;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    public static Ascensor[] creaAscensorsEnEscala(int quants) {
        Ascensor[] ascensors = new Ascensor[quants];
        for (int i = 0; i < quants; i++) {
            ascensors[i] = new Ascensor();
            ascensors[i].pis = i;
        }
        return ascensors;
    }

    public static void main(String[] args) {
        if (args.length != 1 || !esEnter(args[0])) {
            System.out.println("Cal indicar un únic valor enter.");
            return;
        }
        int quants = Integer.parseInt(args[0]);
        if (quants <= 0) {
            System.out.println("Cal indicar un únic valor enter.");
            return;
        }
        Ascensor[] ascensors = creaAscensorsEnEscala(quants);
        for (int i = 0; i < ascensors.length; i++) {
            System.out.printf("Ascensor %d al pis %d%n", i, ascensors[i].pis);
        }
    }
}
