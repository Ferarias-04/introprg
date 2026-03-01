/*Fernanda Arias 23/2/2026 - Programa que inverteix l'ordre de les lletres i dígits d'un text mantenint la resta de caràcters en el seu lloc*/
public class TextReves {

    public static void main(String[] args) {

        // demanem el text a l'usuari
        System.out.println("Text?");
        String text = Entrada.readLine();

        // invertim les lletres i dígits usant UtilString
        System.out.println(UtilString.inverteixLletres(text));
    }
}
