/*
    Fernanda Arias 2/04/2026
    30_13
    Usa la classe Ascensor protegida
*/
public class UsaAscensor {

    public static void main(String[] args) {
        Ascensor ascensor = new Ascensor();
        System.out.println("Pis inicial: " + ascensor.getPis());
        System.out.println("Moviment inicial: " + ascensor.getMoviment());
        if (args.length >= 1 && UtilString.esEnter(args[0])) {
            ascensor.setPis(Integer.parseInt(args[0]));
        }
        if (args.length >= 2) {
            ascensor.setMoviment(args[1]);
        }
        System.out.println("Pis final: " + ascensor.getPis());
        System.out.println("Moviment final: " + ascensor.getMoviment());
    }
}
