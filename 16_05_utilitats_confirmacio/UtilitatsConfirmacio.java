/* Utilitats de confirmació
 *
 * Aquest mòdul conté diferents utilitats per gestionar les confirmacions
 */

    public class UtilitatsConfirmacio {
    
        public static boolean respostaABoolean(String resposta) {
        
            if (null == resposta) { //si la resposta és null, la donem com a false;
                return false;
            }
            
            resposta = resposta.trim();  // <-- MODIFICACIO: Ignora espais davant i darrere;
            resposta = resposta.toLowerCase();
            
            if (resposta.equals("s") || resposta.equals("y")) {
                return true;
            }
            if (resposta.equals("sí") || resposta.equals("yes")) {
                return true;
            }
            if (resposta.equals("si") || resposta.equals("vale") || resposta.equals("yeah")) {
                return true;
            }
            return false;
        }
    }
