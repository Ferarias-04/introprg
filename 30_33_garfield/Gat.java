/*
    Fernanda Arias 8/4/2026
    Classe Gat amb nom i comportament d'ensinistrament
*/

public class Gat {
    private final String nom;
    private int vides = 7;
    private String posicio = "estirat";

    public Gat(String nom) {
        this(nom, 7, "estirat");
    }

    public Gat(String nom, int vides) {
        this(nom, vides, "estirat");
    }

    public Gat(String nom, String posicio) {
        this(nom, 7, posicio);
    }

    public Gat(String nom, int vides, String posicio) {
        if (nom == null || nom.isEmpty() || nom.trim().isEmpty()) {
            this.nom = "anònim";
        } else {
            this.nom = nom;
        }
        setVides(vides);
        setPosicio(posicio);
    }

    public String getNom() { return nom; }

    public int getVides() { return vides; }

    public void setVides(int vides) {
        if (vides >= 0) this.vides = vides;
    }

    public String getPosicio() { return posicio; }

    public void setPosicio(String posicio) {
        if (posicio.equals("dret") || posicio.equals("assegut") || posicio.equals("estirat")) {
            this.posicio = posicio;
        }
    }

    public boolean esViu() { return vides > 0; }
    public boolean esDret() { return posicio.equals("dret"); }
    public boolean esAssegut() { return posicio.equals("assegut"); }
    public boolean esEstirat() { return posicio.equals("estirat"); }

    public String aixecat() {
        if (esDret()) {
         return "passo de fer res";
        }
        setPosicio("dret");
        return "ja m'aixeco";
    }

    public String seu() {
        if (esAssegut()) {
        return "passo de fer res";
        }
        setPosicio("assegut");
        return "ja m'assec";
    }

    public String estirat() {
        if (esEstirat()){
         return "passo de fer res";
        }
        setPosicio("estirat");
        return "ja m'estiro";
    }
}
