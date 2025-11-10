/* Fernanda Arias 10/11/2025 Activitat 14_04 Enters de principi a fi.*/

    public class NaturalsEntre {
        public static void main(String[] args) {
        System.out.println("Valor inicial?");
        int inici = Integer.parseInt(Entrada.readLine());
        if (inici < 0) {
            System.out.println("Valor no vàlid");
        } else {
            System.out.println("Valor final?");
            int fi = Integer.parseInt(Entrada.readLine());
            if (fi < 0 || fi < inici) {
                System.out.println("Valor no vàlid");
            } else {
                System.out.println("Salt?");
                int salt = Integer.parseInt(Entrada.readLine());
                if (salt <= 0) {
                    System.out.println("Valor no vàlid");
                } else {
                    int actual = inici;
                    while (actual <= fi) {
                        System.out.println(actual);
                        actual = actual + salt;
                    }
                }
            }
        }
    }
}

