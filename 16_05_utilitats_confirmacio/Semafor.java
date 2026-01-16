/*Fernanda Arias 16/01/2026, activitat 16_05, farem una nova versió del programa Semafor, el que farà serà assegurar-se de que la persona sigui major d'edat abans de donar consell.*/

    public class Semafor {
        public static void main(String[] args) {
        
            System.out.println("Ets major d'edat?");
            String resposta = Entrada.readLine();
            
            if (UtilitatsConfirmacio.respostaABoolean(resposta)) {
                System.out.println("Color?");
                String color = Entrada.readLine();
                
                if (color.equalsIgnoreCase("verd")) {
                    System.out.println("passa");
                } else if (color.equalsIgnoreCase("groc")) {
                    System.out.println("corre!");
                } else if (color.equalsIgnoreCase("vermell")) {
                    System.out.println("espera");
                } else {
                    System.out.println("ves a l'oculista");
                }
                
            } else {
                System.out.println("No pots fer servir aquest programa sense supervisió");
            }
        }
    }
