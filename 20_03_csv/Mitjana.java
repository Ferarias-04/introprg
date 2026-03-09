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
        
        if (numExamens < 2) {
            System.out.println("Com a mínim 2 exàmens.");
        } else {
            System.out.println("Càlcul de la mitjana de notes per " + numExamens + " exàmens");
            
            BufferedReader br = new BufferedReader(new FileReader("notes.csv"));
            br.readLine(); // Ignorar capçaleres
            
            String linia = br.readLine(); // Llegim la primera línia de dades
            
            if (linia == null) {
                System.out.println("El fitxer notes.csv no conté cap nota.");
            } else {
                while (linia != null) {
                    String[] parts = linia.split(",");
                    
                    String nom = UtilString.eliminarEspais(parts[0]);
                    if (nom.length() != 0) {
                        double suma = 0;
                        for (int i = 1; i <= numExamens; i++) {
                            if (i < parts.length && UtilString.esNumeric(parts[i])) {
                                suma += Integer.parseInt(UtilString.eliminarEspais(parts[i]));
                            }
                        }
                        
                        double mitjana = suma / numExamens;
                        System.out.printf("%s (%.2f)%n", nom, mitjana);
                    }
                    
                    linia = br.readLine();
                }
            }
            
            br.close();
        }
    }
}
