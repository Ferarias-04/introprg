/*
    Fernanda Arias 2/04/2026
    30_15
    Usa els metodes de consulta de l'Ascensor
*/

public class UsaAscensor {
    public static boolean esEnter(String s) {
        if (s == null || s.length() == 0) return false;
        int i = 0;
        if (s.charAt(0) == '-') i = 1;
        if (i == s.length()) return false;
        for (; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Ascensor ascensor = new Ascensor();
        System.out.println("Pis inicial: " + ascensor.getPis());
        System.out.println("Moviment inicial: " + ascensor.getMoviment());
        System.out.println("Introdueix nou pis:");
        String nouPis = Entrada.readLine();
        if (esEnter(nouPis)) {
            ascensor.setPis(Integer.parseInt(nouPis));
        }
        System.out.println("Introdueix nou moviment:");
        ascensor.setMoviment(Entrada.readLine());
        System.out.println("Pis final: " + ascensor.getPis());
        System.out.println("Moviment final: " + ascensor.getMoviment());
        System.out.println("Estat de l'ascensor: " + ascensor.comEsta());
    }
}
