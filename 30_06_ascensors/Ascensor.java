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
        int quants = Integer.parseInt(Entrada.readLine());
        Ascensor[] ascensors = creaAscensorsEnEscala(quants);
        for (int i = 0; i < ascensors.length; i++) {
            System.out.printf("Ascensor %d al pis %d%n", i, ascensors[i].pis);
        }
    }
}
