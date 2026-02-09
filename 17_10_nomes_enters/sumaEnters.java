/*Fernanda Arias 2/2/2026 activitat 17_10 farem un programa que a partir dels arguments que rebi per línia de comandes, mostri el resultat de sumar els enters que rebi.*/

    public class SumaEnters {
        public static void main(String[] args) {
        int[] enters = filtraEnters(args);
        int suma = sumaEnters(enters);
        System.out.println(suma);
    }

    // nombre d'enters a valors
    public static int quantsEnters(String[] valors) {
        int comptador = 0;

        for (int i = 0; i < valors.length; i++) {
            if (UtilString.esEnter(valors[i])) {
                comptador++;
            }
        }
        return comptador;
    }

    // enters que hi ha a valors
    public static int[] filtraEnters(String[] valors) {
        int quants = quantsEnters(valors);
        int[] resultat = new int[quants];

        int pos = 0;
        for (int i = 0; i < valors.length; i++) {
            if (UtilString.esEnter(valors[i])) {
                resultat[pos] = Integer.parseInt(valors[i]);
                pos++;
            }
        }
        return resultat;
    }

    // suma dels valors
    public static int sumaEnters(int[] valors) {
        int suma = 0;

        for (int i = 0; i < valors.length; i++) {
            suma = suma + valors[i];
        }
        return suma;
    }
}

