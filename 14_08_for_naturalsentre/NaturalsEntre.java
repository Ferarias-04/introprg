/* Fernanda Arias 11/11/2025 Activitat 14_08, farem una nova versió del programa 14_04 utilitzant aquesta vegada el bucle for.*/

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
                    for (int actual = inici; actual <= fi; actual = actual + salt) {
                        System.out.println(actual);
                }
             }
          }
       }
    }
 }
