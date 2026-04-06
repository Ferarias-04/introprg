/*
    Fernanda Arias 6/4/2026
    Classe GatRenat amb patro singleton
    Singleton significa que una classe tingui una única instància en tota la app i proporciona un punt d'accés global a ella.
*/

public class GatRenat {
    private static GatRenat instancia = null;
    private int vides = 7;
    private String posicio = "estirat";

    private GatRenat(int vides, String posicio) {
        setVides(vides);
        setPosicio(posicio);
    }

    public static GatRenat getInstancia() {
        if (instancia == null) {
            instancia = new GatRenat(7, "estirat");
        }
        return instancia;
    }

    public static GatRenat getInstancia(int vides) {
        if (instancia == null) {
            instancia = new GatRenat(vides, "estirat");
        } else {
            instancia.setVides(vides);
        }
        return instancia;
    }

    public static GatRenat getInstancia(String posicio) {
        if (instancia == null) {
            instancia = new GatRenat(7, posicio);
        } else {
            instancia.setPosicio(posicio);
        }
        return instancia;
    }

    public static GatRenat getInstancia(int vides, String posicio) {
        if (instancia == null) {
            instancia = new GatRenat(vides, posicio);
        } else {
            instancia.setVides(vides);
            instancia.setPosicio(posicio);
        }
        return instancia;
    }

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

    @Override
    public String toString() {
        return String.format("Vides: %d. Posició: %s", vides, posicio);
    }
}
