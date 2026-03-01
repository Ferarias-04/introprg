/*Fernanda Arias 23/2/2026 - Programa que inverteix l'ordre de les lletres de cada paraula mantenint majúscules i minúscules*/
public class ParaulesReves {
    public static void main(String[] args) {

        // demanem el text a l'usuari
        System.out.println("Text?");
        String text = Entrada.readLine();

        // invertim les paraules i copiem el patró de majúscules/minúscules
        String invertit = UtilString.inverteixParaules(text);
        String resultat = UtilString.copiaCas(invertit, text);

        System.out.println(resultat);
    }
}
