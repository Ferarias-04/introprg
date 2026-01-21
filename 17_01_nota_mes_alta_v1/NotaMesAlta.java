/*Fernanda Arias 21/01/2026, activitat 17_01 farem un programa on vagi demanant notes i al finalitzar doni la nota més alta introduida.*/

    public class NotaMesAlta {
        public static void main(String[] args) {
        
            System.out.println("Introdueix les notes (-1 per finalitzar)");
            int maxima = 0;
            int comptador = 0;
            
            int nota = Integer.parseInt(Entrada.readLine());
            
            while (nota >= 0) {
                comptador++;
                
                if (nota > maxima) {
                    maxima = nota;
                }
                
                nota = Integer.parseInt(Entrada.readLine());
            }
            if (comptador < 2) {
                System.out.println("Com a mínim calen dues notes");
            } else {
                System.out.println("La nota més alta és " + maxima);
            }
        }
    }
