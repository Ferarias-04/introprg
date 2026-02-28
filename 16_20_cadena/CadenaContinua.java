/*Fernanda Arias 23/2/2026, activitat nova versió de CadenaContinua amb UtilString i control d'errors*/
public class CadenaContinua {
    public static void main(String[] args) {

        System.out.println("Text?");
        String text = Entrada.readLine();

        if (text.isBlank()) {
            System.out.println("ERROR: el text no conté caràcters no blancs");
        } else {
            System.out.println("Nombre?");
            String nombreStr = Entrada.readLine();

            if (!UtilString.esEnter(nombreStr)) {
                System.out.println("error");
            } else {
                int nombre = Integer.parseInt(nombreStr);
                String resultat = UtilString.cadenaContinua(text, nombre);
                System.out.println(resultat);
            }
        }
    }
}
