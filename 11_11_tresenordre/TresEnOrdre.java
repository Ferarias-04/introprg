/* Fernanda Arias 7/10/2025 Exercici 11_11 Tres en ordre */

/* Desenvolupa un programa que demani tres números i escrigui els tres números ordenats creixentment (de menor a major).*/


  
   
   public class TresEnOrdre {
   public static void main(String[]args) {
    
        System.out.println("Primer?");
         int a = Integer.parseInt(Entrada.readLine());
        System.out.println("Segon?");
         int b = Integer.parseInt(Entrada.readLine());
        System.out.println("Tercer?");
         int c = Integer.parseInt(Entrada.readLine());
   
   
    if (a > b) {
        int temp = a;
        a = b;
        b = temp;
    }
    if (b > c) {
        int temp = b;
        b = c;
        c = temp;
    }
    if (a > b) {
        int temp = a;
        a = b;
        b = temp;
    }
   
   System.out.println(a + "," + " " + b + " i " + c);
   
        }
   
   }
