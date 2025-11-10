/* Fernanda Arias 10/11/2025 Activitat 14_03, al introduir un numero per exemple 12, ens mostrarà tots els numeros parells.*/

   public class NaturalsParells {
       public static void main(String[] args) {
       
        int numero = Integer.parseInt(args[0]);
        if (numero <= 0) {
            System.out.println("Cap valor parell creixent entre 1 i " + numero);
        } else {
        
            int contador = 2;
        
            while (contador <= numero) {
             System.out.println(contador);
             contador = contador + 2;
            }
        
        }  
    }
}

