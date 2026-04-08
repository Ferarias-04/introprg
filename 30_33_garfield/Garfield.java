/*
    Fernanda Arias 8/4/2026
    Classe Garfield que hereta de Gat amb comportament especial
*/

public class Garfield extends Gat {
    public Garfield() {
        super("Garfield", 9, "estirat");
    }

    @Override
    public void setVides(int vides) {
        if (vides >= 0 && vides <= 9) {
         super.setVides(vides);
        }
    }

    @Override
    public String aixecat() {
        if (esDret()) {
        return "passo de fer res";
        }
        if (!esAssegut()) {
        return "passo de fer res";
        }
        setPosicio("dret");
        return "ja m'aixeco";
    }

    @Override
    public String estirat() {
        if (esEstirat()) {
        return "passo de fer res";
        }
        if (!esAssegut()) {
        return "passo de fer res";
        }
        setPosicio("estirat");
        return "Bai Maitea, bai";
    }
}
