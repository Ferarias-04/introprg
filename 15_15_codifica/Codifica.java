/*Fernanda Arias 9/1/2026, activitat 15_15 farem un programa que demani un text i el retorni codificat, canviant les lletres per la seguent al alfabet, per exemple de la a --> b.*/

    public class Codifica {
        public static void main(String[] args) {
        
            System.out.println("Text?");
            String text = Entrada.readLine();
            mostraCodificat(text);
        }
        public static void mostraCodificat(String text) {
        
            for (int i = 0; i < text.length(); i++) {
                char c = text.charAt(i);
                
                if (c >= 'a' && c <= 'z') {
                    if (c == 'z') {
                        System.out.print('a');
                    } else {
                    //imprimeix la seguent lletra del alafabet, suma 1 al codi del caràcter per obtenir la seguent lletra
                        System.out.print((char)(c +1));
                    }
                } else {
                    System.out.print(c);
                }
            }
            System.out.println();
        }
    }

