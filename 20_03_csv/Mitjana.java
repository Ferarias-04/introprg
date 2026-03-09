/* Fernanda Arias 9/3/2026
   20_03
   Programa que calcula mitjançant un .csv la nota mitjana que han tret els alumnes als exàmens.
*/

    import java.io.*;
    public class Mitjana {
        public static void main(String[] args) throws IOException {
        
        int numExamens = 6;
        if (args.length > 0 && UtilString.esNumeric(args[0])) {
            numExamens = Integer.parseInt(UtilString.eliminarEspais(args[0]));
        }
        System.out.println("Càlcul de la mitjana de notes per " + numExamens + " exàmens");
        
        BufferedReader br = new BufferedReader(new FileReader("notes.csv"));
        br.readLine();
        
        String linia;
        while ((linia = br.readLine()) != null) {
            String[] parts = linia.split(",");
            
            String nom = UtilString.eliminarEspais(parts[0]);
            if (nom.length() == 0) {
                continue;
            }
            
            double suma = 0;
            for (int i = 0; i <= numExamens; i++){
                if (i < parts.length && UtilString.esNumeric(parts[i])) {
                    suma += Integer.parseInt(UtilString.eliminarEspais(parts[i]));
                }
            }
            
            double mitjana = suma / numExamens;
            System.out.printf("%s (%.2f)%n", nom, mitjana);
        }
        
        br.close();
        }
    }
