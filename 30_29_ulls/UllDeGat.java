/*
    Fernanda Arias 6/4/2026
    Classe UllDeGat amb estat obert o tancat
*/

public class UllDeGat {
    private boolean obert;

    public UllDeGat() {
        this.obert = false;
    }

    public UllDeGat(boolean obert) {
        this.obert = obert;
    }

    public void obret() {
        obert = true;
    }

    public void tancat() {
        obert = false;
    }

    public boolean esObert() {
        return obert;
    }
}
