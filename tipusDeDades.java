/* Fernanda Arias tipus de dades simples i compostes (String)*/

    public class tipusDeDades {
        public static void main(String[] args) {
            //Enters
            int numero = Integer.MAX_VALUE;
            short enterCurt;
            byte enterDe8Bits = 127 + 1;
            long enterLlarg;
            
            System.out.println("Nombre de bits enter:" + Integer.SIZE);
            System.out.println("L'enter més gran 2^31 -1: " + Integer.MAX_VALUE);
            
            System.out.println("Nombre de bits d'un byte:" + Byte.SIZE);
            System.out.println("L'enter més gran 2^7 -1: " + Byte.MIN_VALUE);
            System.out.println("L'enter més gran 2^7 -1: " + Byte.MAX_VALUE);
            
            byte enterDe8Bits2 = enterDe8Bits ++;
            System.out.println("He desbordat el limit " + enterDe8Bits2);
      
            //REALS 
            double real = 3E14; // 3E14 (3x10^14)
            float realCurt = 3.14f;
            
            
            //booleà
            boolean expressioBooleana = 2 < 34; //true, false
            
            //CARACTER
            char lletra = 'a';
            
            String cadena = "Bon dia";
            
      
      
      
      
      
      
      
      
      
      
      
      
      
      
        }
     }
