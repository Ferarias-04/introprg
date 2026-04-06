/*
    Fernanda Arias 6/4/2026
    Classe GatRenat amb composicio d'UllDeGat
*/

public class GatRenat {
    private String posicio;
    private UllDeGat ullDret;
    private UllDeGat ullEsquerre;

    public GatRenat() {
        this("estirat");
    }

    public GatRenat(String posicio) {
        ullDret = new UllDeGat();
        ullEsquerre = new UllDeGat();
        this.posicio = "estirat";
        setPosicio(posicio);
    }

    public String getPosicio() { return posicio; }

    public void setPosicio(String posicio) {
        if (posicio.equals("dret")) {
            this.posicio = posicio;
            ullDret.obret();
            ullEsquerre.obret();
        } else if (posicio.equals("assegut")) {
            this.posicio = posicio;
            ullDret.obret();
            ullEsquerre.tancat();
        } else if (posicio.equals("estirat")) {
            this.posicio = posicio;
            ullDret.tancat();
            ullEsquerre.tancat();
        }
    }

    public UllDeGat getUllDret() {
        return new UllDeGat(ullDret.esObert());
    }

    public UllDeGat getUllEsquerre() {
        return new UllDeGat(ullEsquerre.esObert());
    }

    public String aixecat() {
        if (posicio.equals("dret")) return "passo de fer res";
        setPosicio("dret");
        return "ja m'aixeco";
    }

    public String seu() {
        if (posicio.equals("assegut")) return "passo de fer res";
        setPosicio("assegut");
        return "ja m'assec";
    }

    public String estirat() {
        if (posicio.equals("estirat")) return "passo de fer res";
        setPosicio("estirat");
        return "ja m'estiro";
    }

    public static void main(String[] args) {
        GatRenat renat = new GatRenat();
        System.out.printf("Quan està %s: %b + %b%n",
                renat.getPosicio(),
                renat.getUllDret().esObert(),
                renat.getUllEsquerre().esObert());
        renat.seu();
        System.out.printf("Quan està %s: %b + %b%n",
                renat.getPosicio(),
                renat.getUllDret().esObert(),
                renat.getUllEsquerre().esObert());
        renat.aixecat();
        System.out.printf("Quan està %s: %b + %b%n",
                renat.getPosicio(),
                renat.getUllDret().esObert(),
                renat.getUllEsquerre().esObert());
    }
}
