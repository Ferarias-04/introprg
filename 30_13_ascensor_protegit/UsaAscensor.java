/*
    Fernanda Arias 18/03/2026
    30_13
    Usa la classe Ascensor protegida
*/
public class UsaAscensor {
    public static boolean esEnter(String s) {
        if (s == null || s.length() == 0){
         return false;
        }
        int i = 0;
        if (s.charAt(0) == '-') {
         i = 1;
        } 
        if (i == s.length()) {
         return false;
        } 
        for (; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
            return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Ascensor ascensor = new Ascensor();
        System.out.println("Pis inicial: " + ascensor.getPis());
        System.out.println("Moviment inicial: " + ascensor.getMoviment());
        if (args.length >= 1 && esEnter(args[0])) {
            ascensor.setPis(Integer.parseInt(args[0]));
        }
        if (args.length >= 2) {
            ascensor.setMoviment(args[1]);
        }
        System.out.println("Pis final: " + ascensor.getPis());
        System.out.println("Moviment final: " + ascensor.getMoviment());
    }
}
