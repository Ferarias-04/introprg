/*
    Fernanda Arias 7/4/2026
    Classe GatRenat que hereta de Gat
*/

public class GatRenat extends Gat {

    public boolean esViu() {
        return getVides() > 0;
    }

    public boolean esDret() {
        return getPosicio().equals("dret");
    }

    public boolean esAssegut() {
        return getPosicio().equals("assegut");
    }

    public boolean esEstirat() {
        return getPosicio().equals("estirat");
    }

    public String aixecat() {
        if (esDret()) return "passo de fer res";
        setPosicio("dret");
        return "ja m'aixeco";
    }

    public String seu() {
        if (esAssegut()) return "passo de fer res";
        setPosicio("assegut");
        return "ja m'assec";
    }

    public String estirat() {
        if (esEstirat()) return "passo de fer res";
        setPosicio("estirat");
        return "ja m'estiro";
    }
}
