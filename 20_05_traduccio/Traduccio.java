/*
    Fernanda Arias 15/03/2026
    Aquest programa llegeix un fitxer de text i el reemplaça paraules o frases.
    El resultat amb els canvis aplicats s'escriuen en un tercer fitxer.
*/

   import java.io.*;

public class Traduccio {

    public static String tradueixLinia(String linia, String fitxerTraduccio) throws IOException {
        // Primera lectura: contar líneas válidas
        BufferedReader reader = new BufferedReader(new FileReader(fitxerTraduccio));
        int numLinies = 0;
        String lineaCSV;
        while ((lineaCSV = reader.readLine()) != null) {
            if (lineaCSV.split(",").length == 2) numLinies++;
        }
        reader.close();

        // Ahora ya sabemos el tamaño exacto
        String[] clausVistes = new String[numLinies];
        int numClaus = 0;

        // Segunda lectura: procesar las líneas
        reader = new BufferedReader(new FileReader(fitxerTraduccio));
        while ((lineaCSV = reader.readLine()) != null) {
            String[] parts = lineaCSV.split(",");
            if (parts.length != 2) continue;

            String clau = UtilString.eliminarEspais(parts[0]);
            String valor = UtilString.eliminarEspais(parts[1]);

            boolean jaVista = false;
            for (int i = 0; i < numClaus; i++) {
                if (clausVistes[i].equals(clau)) {
                    jaVista = true;
                    break;
                }
            }
            if (!jaVista) {
                clausVistes[numClaus] = clau;
                numClaus++;
                linia = linia.replace(clau, valor);
            }
        }
        reader.close();
        return linia;
    }

    public static void tradueix(String fitxerOrigen, String fitxerTraduccio, String fitxerDestinacio) throws IOException {
        BufferedReader origen = new BufferedReader(new FileReader(fitxerOrigen));
        BufferedWriter desti = new BufferedWriter(new FileWriter(fitxerDestinacio));
        String linia;

        while ((linia = origen.readLine()) != null) {
            String liniaTraduida = tradueixLinia(linia, fitxerTraduccio);
            desti.write(liniaTraduida);
            desti.newLine();
        }
        origen.close();
        desti.close();
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 3) {
            System.out.println("Cal especificar els fitxers origen, traduccio i destinació");
            return;
        }
        tradueix(args[0], args[1], args[2]);
    }
}
