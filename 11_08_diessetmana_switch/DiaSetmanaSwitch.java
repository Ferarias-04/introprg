/* Fernanda Arias 7/10/2025 Exercici 11_08 Els dies de la setmana (revisitat) */

    public class DiaSetmanaSwitch {
        public static void main(String[] args) {
        int numero = Integer.parseInt(args[0]);

        switch (numero) {
            case 1:
                System.out.println("Dilluns");
                break;
            case 2:
                System.out.println("Dimarts");
                break;
            case 3:
                System.out.println("Dimecres");
                break;
            case 4:
                System.out.println("Dijous");
                break;
            case 5:
                System.out.println("Divendres");
                break;
            case 6:
                System.out.println("Dissabte");
                break;
            case 7:
                System.out.println("Diumenge");
                break;
            default:
                System.out.println("Error"); 
                break;
        
        
             }
        
         }
    }
