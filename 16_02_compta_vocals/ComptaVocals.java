/*Fernanda Arias 12/01/2026, activitat 16_02, farem una nova versió utilitzant mòduls d'un programa que ens donen al enunciat.*/

    public class ComptaVocals {
        public static void main(String[] args) {
            
            System.out.println("Introdueix un text");
            String entrada = Entrada.readLine();
            String vocals = "aàeèéiíïoóòuúü";
            
            for (int i = 0; i < vocals.length(); i++) {
                char v = vocals.charAt(i);
                int quantes = quantesOcurrencies(entrada, v);
                mostraOcurrencies(v, quantes);
            }
        }
        public static void mostraOcurrencies(char lletra, int quantes) {
            
            System.out.println("Nombre de '" + lletra + "'s: " + quantes);
        }
        public static int quantesOcurrencies(String text, char lletra) {
            
            int comptador = 0;
            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == lletra) {
                    comptador++;
                }
            }
            return comptador;
        }
    }
