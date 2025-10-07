/* Fernanda Arias 7/10/2025 Exercici 11_11 Tres en ordre */

/* Desenvolupa un programa que demani tres números i escrigui els tres números ordenats creixentment (de menor a major).*/


   import java.util.Scanner;
   
   public class TresEnOrdre {
   public static void main(String[]args) {
    Scanner sc = new Scanner(System.in);
   
    System.out.println("Primer?");
    int a = sc.nextInt();
   
    System.out.println("Segon?");
    int b = sc.nextInt();
   
    System.out.println("Tercer?");
    int c = sc.nextInt();
   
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
