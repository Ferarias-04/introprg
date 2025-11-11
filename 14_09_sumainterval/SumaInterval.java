/* Fernanda Arias 11/11/2025 Activitat 14_09 farem un programa que demani dos valor i els sumi, a més sumarà també el numeros que hi hagi entre mig incloent-los. També farem que surtin per pantalla els càlculs intermitjos.*/

    public class SumaInterval {
        public static void main(String[] args) {

        System.out.println("primer?");
        int primer = Integer.parseInt(Entrada.readLine());
        
        if (primer < 0) {
            System.out.println("Valor no vàlid");
        } else {
            System.out.println("segon?");
            int segon = Integer.parseInt(Entrada.readLine());
            
            if (segon < 0) {
                System.out.println("Valor no vàlid");
            } else {
                int inici;
                int fi;

                if (primer < segon) {
                    inici = primer;
                    fi = segon;
                } else {
                    inici = segon;
                    fi = primer;
                }

                int suma = 0;
                for (int i = inici; i <= fi; i = i + 1) {
                    System.out.println(suma + " + " + i + " = " + (suma + i));
                    suma = suma + i;
                }
            }
        }
    }
}

