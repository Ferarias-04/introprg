/*
    Fernanda Arias 6/4/2026
    Classe GatRenat amb composicio de Picarol
*/

public class GatRenat {
    private String posicio = "estirat";
    private Picarol picarol = null;

    public GatRenat() {
    }

    public GatRenat(String posicio) {
        setPosicio(posicio);
    }

    public String getPosicio() { return posicio; }

    public void setPosicio(String posicio) {
        if (posicio.equals("dret") || posicio.equals("assegut") || posicio.equals("estirat")) {
            this.posicio = posicio;
        }
    }

    public boolean hiHaPicarol() {
        return picarol != null;
    }

    public Picarol agafaPicarol(Picarol picarol) {
        Picarol anterior = this.picarol;
        this.picarol = picarol;
        return anterior;
    }

    public Picarol deixaPicarol() {
        Picarol anterior = this.picarol;
        this.picarol = null;
        return anterior;
    }

    public String aixecat() {
        if (posicio.equals("dret")) return "passo de fer res";
        posicio = "dret";
        if (hiHaPicarol()) picarol.sona();
        return "ja m'aixeco";
    }

    public String seu() {
        if (posicio.equals("assegut")) return "passo de fer res";
        posicio = "assegut";
        if (hiHaPicarol()) picarol.sona();
        return "ja m'assec";
    }

    public String estirat() {
        if (posicio.equals("estirat")) return "passo de fer res";
        posicio = "estirat";
        if (hiHaPicarol()) picarol.sona();
        return "ja m'estiro";
    }
}
