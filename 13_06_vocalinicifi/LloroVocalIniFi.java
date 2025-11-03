/* Fernanda Arias 3/11/2025 Activitat 13_06 Lloro vocal.*/

    public class LloroVocalIniFi {
        public static void main(String[] args) {
        String paraula;

        System.out.println("Paraula?");
        paraula = Entrada.readLine();

        while (!paraula.isBlank()) {
            String minuscules = paraula.toLowerCase();

            char primera = minuscules.charAt(0);
            char ultima = minuscules.charAt(minuscules.length() - 1);

            if ((primera == ultima) && 
                (primera == 'a' || primera == 'e' || primera == 'i' || primera == 'o'   || primera == 'u')) {
                System.out.println("Repeteixo: " + paraula);
            }

            System.out.println("Paraula?");
            paraula = Entrada.readLine();
        }

        System.out.println("Adéu");
    }
}

