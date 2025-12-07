
    public class prova2 {
        public static void main(String[] args) {
        
        String paraula = "menjar";
        boolean hasTrobat = false;
        
        for (int i = 0; i < paraula.length(); i++) {
            char caract = paraula.charAt(i);
            if (caract == 'j'  && hasTrobat==false) {
                System.out.println("S'ha trobat una j a la posició " +i);
            }
        }
        
        }
    }
