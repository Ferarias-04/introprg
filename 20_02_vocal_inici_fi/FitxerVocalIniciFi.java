/* Fernanda Arias 5/3/26, programa que llegeix un programa i ens mostra les paraules que començen o acaben en vocal.*/

    import java.io.*;
    
    public class FitxerVocalIniciFi {
        public static void main(String[] args) throws IOException {
        
            BufferedReader bufferedReader = new BufferedReader(new FileReader("frases.txt"));
            String linia = bufferedReader.readLine();
            
            while (linia != null) {
                char primer = linia.charAt(0);
                char ultim = linia.charAt(linia.length() -1);
                
                if (UtilString.esVocal(primer) || UtilString.esVocal(ultim)) {
                    System.out.println(linia);
                }
                linia = bufferedReader.readLine();
            }
            bufferedReader.close();
        }
    }
