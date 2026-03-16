/*
    Fernanda Arias 16/03/2026
    Aquesta biblioteca permet registrar esdeveniments d'un programa en un fitxer de log (log.txt).
    Ofereix quatre nivells de registre: ERROR, WARNING, INFO i DEBUG, cadascun amb el seu mètode.
    Cada entrada al log inclou un número seqüencial, el tipus de missatge i el text proporcionat.
*/

import java.io.*;

public class Log {

    private static int comptador = 0;

    public static void reset() {
        comptador = 0;
    }

    private static String escriuLog(String tipus, String missatge) throws IOException {
        comptador++;
        String linia = "[" + comptador + "] " + tipus + ": " + missatge;
        BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true));
        writer.write(linia);
        writer.newLine();
        writer.close();
        return linia;
    }

    public static String printError(String missatge) throws IOException {
        return escriuLog("ERROR", missatge);
    }

    public static String printWarning(String missatge) throws IOException {
        return escriuLog("WARNING", missatge);
    }

    public static String printInfo(String missatge) throws IOException {
        return escriuLog("INFO", missatge);
    }

    public static String printDebug(String missatge) throws IOException {
        return escriuLog("DEBUG", missatge);
    }
}
