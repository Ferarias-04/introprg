/* Fernanda Arias Activitat 11_17 metge virtual. Depenent el que tinguis et recomana una cosa o una altre.*/

     public class Metge {
        public static void main(String[] args) {

        System.out.println("Esternuts? (sí o no)");
        String esternuts = Entrada.readLine();
        String malDeCap = "no";
        String tos = "no";

        if (esternuts.equals("sí")) {
            System.out.println("Mal de cap? (sí o no)");
            malDeCap = Entrada.readLine();

            if (malDeCap.equals("sí")) {
                System.out.println("Problemes d'estómac? (sí o no)");
                String estomac = Entrada.readLine();

                if (estomac.equals("sí")) {
                    System.out.println("Pren paracetamol");
                } else {
                    System.out.println("Pren aspirina");
                }

          }  
        } if (esternuts.equals("no") && malDeCap.equals("no") || (esternuts.equals("sí") && malDeCap.equals("no"))) {
          
                System.out.println("Tos? (sí o no)");
                tos = Entrada.readLine();

                if (tos.equals("sí")) {
                    System.out.println("Edat?");
                    int edat = Integer.parseInt(Entrada.readLine());

                    if (edat < 12) {
                        System.out.println("Pren un carmel de mel");
                    } else {
                        System.out.println("Pren un carmel d'eucaliptus");
                    }
                } else {
                    System.out.println("Vine a la consulta");
                }
            }

        
    }
}

        
        
        
        
        
        
        
        
        
        
        
        
        
        
   
