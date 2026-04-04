/*
    Fernanda Arias 4/4/2026
    Classe GatRenat amb multiples constructors usant this()
*/

public class GatRenat {
    private int vides = 7;
    private String posicio = "estirat";

    public GatRenat(int vides, String posicio) {
        setVides(vides);
        setPosicio(posicio);
    }

    public GatRenat() {
        this(7, "estirat");
    }

    public GatRenat(int vides) {
        this(vides, "estirat");
    }

    public GatRenat(String posicio) {
        this(7, posicio);
    }

    public int getVides() { return vides; }

    public void setVides(int vides) {
        if (vides >= 0) {
            this.vides = vides;
        }
    }

    public String getPosicio() { return posicio; }

    public void setPosicio(String posicio) {
        if (posicio.equals("dret") || posicio.equals("assegut") || posicio.equals("estirat")) {
            this.posicio = posicio;
        }
    }

    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }

    public static void main(String[] args) {
        GatRenat[] renats = {
            new GatRenat(),
            new GatRenat(8),
            new GatRenat("dret"),
            new GatRenat(8, "dret")
        };
        for (GatRenat renat: renats) {
            System.out.println(renat);
        }
    }
}
