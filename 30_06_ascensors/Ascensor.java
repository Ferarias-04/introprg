/* 
    Fernanda Arias 18/03/2026
    Crea ascensors en escala
*/
public class Ascensor {
    int pis = 0;

    public static Ascensor[] creaAscensorsEnEscala(int quants) {
        Ascensor[] ascensors = new Ascensor[quants];
        for (int i = 0; i < quants; i++) {
            ascensors[i] = new Ascensor();
            ascensors[i].pis = i;
        }
        return ascensors;
    }

    public static void main(String[] args) {
    if (args.length != 1) {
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
