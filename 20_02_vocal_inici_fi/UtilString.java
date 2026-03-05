
    public class UtilString {
    
    //Retorna true si c és una vocal catalana en minúscula
        public static boolean esVocal(char c) {
            
            boolean vocal = false;
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vocal = true;
            } else if (c == 'à' || c == 'è' || c == 'é' || c == 'í' || c == 'ï') {
                vocal = true;
            } else if (c == 'ò' || c == 'ò' || c == 'ó' || c == 'ú' || c == 'ü') {
                vocal = true;
            }
            
            return vocal;
        }
    }
