/*
    Fernanda Arias 6/4/2026
    Classe Picarol que pot sonar i compta els cops
*/

public class Picarol {
    private int cops = 0;

    public void sona() {
        System.out.println("clink-clink");
        cops++;
    }

    public int vegades() {
        return cops;
    }
}
