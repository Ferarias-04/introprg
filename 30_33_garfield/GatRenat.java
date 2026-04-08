/*
    Fernanda Arias 8/4/2026
    Classe GatRenat que hereta de Gat
*/

public class GatRenat extends Gat {
    public GatRenat() {
        this(7, "estirat");
    }

    public GatRenat(int vides) {
        this(vides, "estirat");
    }

    public GatRenat(String posicio) {
        this(7, posicio);
    }

    public GatRenat(int vides, String posicio) {
        super("Renat", vides, posicio);
    }
}
