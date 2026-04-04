/*
    Fernanda Arias 4/4/2026
    Classe GatRenat amb this per distingir propietat i parametre
*/

public class GatRenat {
    private int vides = 7;
    private String posicio = "estirat";

    public GatRenat(int vides, String posicio) {
        setVides(vides);
        setPosicio(posicio);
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
        System.out.println(new GatRenat(7, "dret"));
    }
}
