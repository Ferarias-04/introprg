/* Fernanda Arias 7/10/2025 Exercici 11_10 Mesos i anys */

 import java.util.Scanner;
 
 public class MesosAnys {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Mes?");
        int mes = sc.nextInt();
        
        System.out.println("Any?");
        int any = sc.nextInt();
        
        int mesAnterior, anyAnterior;
        int mesSeguent, anySeguent;
        
        switch (mes) {
            case 1:
                mesAnterior = 12;
                anyAnterior = any -1;
                mesSeguent = 2;
                anySeguent = any;
                break;
            case 12:
                mesAnterior = 11;
                anyAnterior = any;
                mesSeguent = 1;
                anySeguent = any + 1;
                break;
            default:
                mesAnterior = mes -1;
                anyAnterior = any;
                mesSeguent = mes + 1;
                anySeguent = any;
                break;
                
       }
        
        System.out.println("Mes anterior" + " " + mesAnterior + "/" + anyAnterior + " i " + " " + "mes següent" + " " + mesSeguent + "/" + anySeguent);
        
      }
        
  } 
        
        
       
