/*
    Fernanda Arias 4/4/2026
    Classe Ascensor amb metodes d'accio interactius
*/

public class Ascensor {
    private int pis = -1;
    private String moviment = "aturat";

    public int getPis() {
        return pis;
    }

    public void setPis(int nouPis) {
        if (nouPis >= -1 && nouPis <= 10) {
            pis = nouPis;
        }
    }

    public String getMoviment() {
        return moviment;
    }

    public void setMoviment(String nouMoviment) {
        if (nouMoviment.equals("aturat") || nouMoviment.equals("pujant") || nouMoviment.equals("baixant")) {
            moviment = nouMoviment;
        }
    }

    public boolean esAbaix() {
        return pis == -1;
    }

    public boolean esAdalt() {
        return pis == 10;
    }

    public boolean esAturat() {
        return moviment.equals("aturat");
    }

    public boolean esEnMoviment() {
        return moviment.equals("pujant") || moviment.equals("baixant");
    }

    public boolean esPujant() {
        return moviment.equals("pujant");
    }

    public boolean esBaixant() {
        return moviment.equals("baixant");
    }

    public String comEsta() {
        return moviment + " al pis " + pis;
    }

    public boolean aturat() {
        if (esAturat()) return false;
        moviment = "aturat";
        return true;
    }

    public boolean arrencaAmunt() {
        if (!esAturat()) return false;
        moviment = "pujant";
        return true;
    }

    public boolean arrencaAbaix() {
        if (!esAturat()) return false;
        moviment = "baixant";
        return true;
    }

    public int seguentPis() {
        if (esAturat()) return pis;
        if (esPujant()) {
            if (pis == 10) {
                pis = 9;
                moviment = "baixant";
            } else {
                pis = pis + 1;
            }
        } else {
            if (pis == -1) {
                pis = 0;
                moviment = "pujant";
            } else {
                pis = pis - 1;
            }
        }
        return pis;
    }
}
