/*
    Fernanda Arias 2/04/2026
    30_12
    Classe GatRenat amb propietats privades i accessors
*/

public class GatRenat {
    private int vides = 7;
    private String posicio = "estirat";

    public int getVides() {
        return vides;
    }

    public void setVides(int novesVides) {
        if (novesVides >= 0) {
            vides = novesVides;
        }
    }

    public String getPosicio() {
        return posicio;
    }

    public void setPosicio(String novaPosicio) {
        if (novaPosicio.equals("dret") || novaPosicio.equals("assegut") ||              novaPosicio.equals("estirat")) {
            posicio = novaPosicio;
        }
    }
}
