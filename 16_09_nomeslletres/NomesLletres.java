/*Fernanda Arias 19/1/2026, activitat 16_09, Nomes lletres amb funcions.*/

    public class NomesLletres {
        public static void main(String[] args) {
            
            System.out.println("Text?");
            String text = Entrada.readLine();
            String nomesLletres = UtilString.nomesLletres(text);
            String separades = UtilString.lletresSeparades(nomesLletres);
            System.out.println(separades);
        }
    }
