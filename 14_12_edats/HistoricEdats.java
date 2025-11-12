/* Fernanda Arias 12/11/2025 Activitat 14_12 Hirtòric d'edats, farem un programa que demanarà el nom d'una persona i l'any en el que estem, el programa el que farà serà dir quants anys tenia la persona en cada any fins arribar a l'actual.*/

    public class HistoricEdats {
        public static void main(String[] args) {
        
        System.out.println("nom?");
        String nom = Entrada.readLine();
        System.out.println("edat?");
        int edat = Integer.parseInt(Entrada.readLine());
        System.out.println("any actual?");
        int anyActual = Integer.parseInt(Entrada.readLine());
        
        //validem
        if (nom.isBlank() || edat < 0 || anyActual < 1971) {
            System.out.println("Entrada incorrecta");
        } else {
            //calculem l'any de naixement
            int anyNaixement = anyActual - edat;
            if (edat == 0) {
                System.out.println("Ádeu " + nom);
            } else if (edat == 1) {
                System.out.println("El " + anyNaixement + " vau néixer");
                System.out.println("Ádeu " + nom);
            }
            else {
                System.out.println("El " + anyNaixement + " vau néixer");
                for (int i = 1; i < edat; i = i + 1) {
                    int any = anyNaixement + i;
                    if (i == 1) {
                        System.out.println("El " + any + " teníeu " + i + " any");
                    } else {
                    System.out.println("El " + any + " teníeu " + i + " anys");
                }
              }
                System.out.println("Adéu " + nom);
            }
        }
     }
  }
