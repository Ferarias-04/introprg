/*Fernanda Arias 9/1/2026, activitat 15_16 farem un programa que dibuixi una piramide amb el text introduit per la linia de comandes*/

    public class PiramideLletres {
        public static void main(String[] args) {
        
            String text = args[0];
            piramitza(text);
        }
        public static void piramitza(String text) {
        
            int mida = text.length();
            
            for (int linia = 0; linia < mida; linia++) {
                
                //punts abans
                //calcula quants punts he de posar davant (i darrera) per a que la linia quedi centrada
                int punts = (mida - linia -1) *2 +1;
                for (int i = 0; i < punts; i++) {
                    System.out.print(".");
                }
                //pujada
                for (int i = 0; i <= linia; i++) {
                    System.out.print(text.charAt(i));
                    if (i < linia) {
                        System.out.print(".");
                    }
                }
                //baixada
                for (int i = linia -1; i >= 0; i--) {
                    System.out.print(".");
                    System.out.print(text.charAt(i));
                }
                //punts després
                for (int i = 0; i < punts; i++) {
                    System.out.print(".");
                }
                System.out.println();
            }
        }
    }
    
    /* la linia  int punts = (mida - linia -1) *2 +1; calcula el nombre de punts que s'han d'imprimir abans i després de les lletres en cada linia de la piràmide per tal de centrar-la correctament. A mesura que baixem, n'hi ha menys perquè la piràmide es va fent més ampla*/
