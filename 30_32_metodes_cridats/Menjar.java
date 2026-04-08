/*
    Fernanda Arias 7/4/2026
    Classe Menjar
    Descriu el que está menjant i mostra per pantalla.
*/

class Menjar {
    private static final String MENJAR_PER_DEFECTE = "sardines";
    private final String nom;
    public Menjar(String nom) {
        if (nom != null && !nom.isEmpty()) {
            this.nom = nom;
        } else {
            this.nom = MENJAR_PER_DEFECTE;
        }
        System.out.println("Neix Menjar(\"" + this.nom + "\")");
    }
    public String toString() {
     return nom;
    }
}
