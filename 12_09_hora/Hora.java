/* Fernanda Arias 3/11/2025 Activitat 12_09, farem mitjançant una entrada de màxim 6 dígits un rellotge que ens indiqui la hora.*/

   public class Hora {
      public static void main(String[] args) {
      System.out.println("00:00:00");
      String entrada = Entrada.readLine();

        if (entrada.isEmpty()) {
            entrada = "0";
        }

        if (entrada.length() > 6) {
            System.out.println("ERROR");
        }
        else if (
            (entrada.length() >= 1 && !Character.isDigit(entrada.charAt(0))) ||
            (entrada.length() >= 2 && !Character.isDigit(entrada.charAt(1))) ||
            (entrada.length() >= 3 && !Character.isDigit(entrada.charAt(2))) ||
            (entrada.length() >= 4 && !Character.isDigit(entrada.charAt(3))) ||
            (entrada.length() >= 5 && !Character.isDigit(entrada.charAt(4))) ||
            (entrada.length() == 6 && !Character.isDigit(entrada.charAt(5)))
        ) {
            System.out.println("ERROR");
        } else {
            if (entrada.length() == 1) entrada = "00000" + entrada;
            else if (entrada.length() == 2) entrada = "0000" + entrada;
            else if (entrada.length() == 3) entrada = "000" + entrada;
            else if (entrada.length() == 4) entrada = "00" + entrada;
            else if (entrada.length() == 5) entrada = "0" + entrada;

            char h1 = entrada.charAt(0);
            char h2 = entrada.charAt(1);
            char m1 = entrada.charAt(2);
            char m2 = entrada.charAt(3);
            char s1 = entrada.charAt(4);
            char s2 = entrada.charAt(5);

            int hores = (h1 - '0') * 10 + (h2 - '0');
            int minuts = (m1 - '0') * 10 + (m2 - '0');
            int segons = (s1 - '0') * 10 + (s2 - '0');

            if (hores < 24 && minuts < 60 && segons < 60) {
                System.out.printf("%02d:%02d:%02d\n", hores, minuts, segons);
            } else {
                System.out.println("ERROR");
            }
        }
    }
}

