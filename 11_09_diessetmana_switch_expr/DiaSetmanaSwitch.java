/* Fernanda Arias 7/10/2025 Exercici 11_09 Els dies de la setmana (revisitat) */
  
    public class DiaSetmanaSwitch {
    public static void main(String[] args) {
        int numero = Integer.parseInt(args[0]);

        String dia = switch (numero) {
            case 1 -> "Dilluns";
            case 2 -> "Dimarts";
            case 3 -> "Dimecres";
            case 4 -> "Dijous";
            case 5 -> "Divendres";
            case 6 -> "Dissabte";
            case 7 -> "Diumenge";
            default -> "Error";
        };

        System.out.println(dia);
    }
}

