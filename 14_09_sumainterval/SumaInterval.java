/* Fernanda Arias 11/11/2025 Activitat 14_09 farem un programa que demani dos valor i els sumi, a més sumarà també el numeros que hi hagi entre mig incloent-los. També farem que surtin per pantalla els càlculs intermitjos.*/

    public class SumaInterval {
        public static void main(String[] args) {
        
        System.out.println("primer?");
        int primer = Integer.parseInt(Entrada.readLine());
        System.out.println("segon?");
        int segon = Integer.parseInt(Entrada.readLine());

        int inici, fi;
        if (primer <= segon) {
            inici = primer;
            fi = segon;
        } else {
            inici = segon;
            fi = primer;
        }

        int suma = 0;
        for (int valor = inici; valor <= fi; valor = valor + 1) {
            System.out.println(suma + " + " + valor + " = " + (suma + valor));
            suma = suma + valor;
        }
    }
}


