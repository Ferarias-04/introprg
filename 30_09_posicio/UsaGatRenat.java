/*
    Fernanda Arias 18/03/2026
    30_09
    Usa la classe GatRenat
*/
public class UsaGatRenat {
    public static void main(String[] args) {
        GatRenat renat = new GatRenat();
        System.out.println("Vides inicials: " + renat.vides);
        System.out.println("Posició inicial: " + renat.posicio);
        renat.posicio = "assegut";
        System.out.println("Posició final: " + renat.posicio);
    }
}
