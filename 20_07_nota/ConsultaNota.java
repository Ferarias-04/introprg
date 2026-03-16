/*
    Fernanda Arias 16/03/2026
    Aquest programa permet consultar la nota d'un alumne en una prova concreta a partir d'un fitxer CSV.
    Funciona en forma de bucle, demanant el nom de l'alumne i la prova fins que l'usuari introdueix un valor    buit.
    Utilitza mòduls per carregar les dades del fitxer i cercar alumnes i proves ignorant majúscules i caràcters especials.
*/

import java.io.*;

public class ConsultaNota {

    public static void main(String[] args) throws IOException {
    String nomFitxer = "notes.csv";

    BufferedReader br = new BufferedReader(new FileReader(nomFitxer));
    String capcalera = br.readLine();
    br.close();

    String[] partsCapcalera = capcalera.split(",");
    boolean capcaleraValida = partsCapcalera.length >= 2 && 
                          UtilString.eliminarEspais(partsCapcalera[0]).equals("alumne") &&
                          UtilString.eliminarEspais(partsCapcalera[1]).length() > 0;

    if (capcalera == null || !capcaleraValida) {
        System.out.println("El fitxer notes.csv no es vàlid");
        return;
    }

    String[] alumnes = carregaAlumnes(nomFitxer);
    String[] proves = carregaProves(nomFitxer);
    int[][] notes = carregaNotes(nomFitxer, alumnes.length, proves.length);

    while (true) {
        System.out.println("Alumne:");
        String nomAlumne = Entrada.readLine();
        if (nomAlumne.equals("")) break;

        int fila = filaAlumne(nomAlumne, alumnes);
        if (fila == -1) {
            System.out.println("Alumne \"" + nomAlumne + "\" no disponible");
            continue;
        }

        System.out.println("Prova:");
        String nomProva = Entrada.readLine();
        if (nomProva.equals("")) break;

        int col = columnaProva(nomProva, proves);
        if (col == -1) {
            System.out.println("Prova \"" + nomProva + "\" no disponible");
            continue;
        }

        int nota = notes[fila][col];
        if (nota == -1) {
            System.out.println("No Presentat");
        } else if (nota == -2) {
            System.out.println("Nota amb valor no numèric o fora de rang");
        } else if (nota == -3) {
            System.out.println("Nota no disponible");
        } else {
            System.out.println("Nota: " + nota);
        }
    }

    System.out.println("Arreveure");
}

    public static String[] carregaAlumnes(String nomFitxer) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(nomFitxer));
        br.readLine();
        int numAlumnes = 0;
        String linia;
        while ((linia = br.readLine()) != null) {
            if (linia.split(",").length > 0) numAlumnes++;
        }
        br.close();

        String[] alumnes = new String[numAlumnes];
        br = new BufferedReader(new FileReader(nomFitxer));
        br.readLine();
        int i = 0;
        while ((linia = br.readLine()) != null) {
            String[] parts = linia.split(",");
            if (parts.length > 0) {
                alumnes[i] = UtilString.eliminarEspais(parts[0]);
                i++;
            }
        }
        br.close();
        return alumnes;
    }

    public static String[] carregaProves(String nomFitxer) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(nomFitxer));
        String capcalera = br.readLine();
        String[] parts = capcalera.split(",");
        String[] proves = new String[parts.length - 1];
        for (int i = 1; i < parts.length; i++) {
            proves[i - 1] = UtilString.eliminarEspais(parts[i]);
        }
        br.close();
        return proves;
    }

    public static int[][] carregaNotes(String nomFitxer, int numAlumnes, int numProves) throws IOException {
        int[][] notes = new int[numAlumnes][numProves];
        BufferedReader br = new BufferedReader(new FileReader(nomFitxer));
        br.readLine();
        String linia;
        int fila = 0;
        while ((linia = br.readLine()) != null && fila < numAlumnes) {
            String[] parts = linia.split(",");
            for (int col = 0; col < numProves; col++) {
                int indexPart = col + 1;
                if (indexPart >= parts.length) {
                    notes[fila][col] = -3;
                } else {
                    String nota = UtilString.eliminarEspais(parts[indexPart]);
                    if (nota.equals("NP")) {
                        notes[fila][col] = -1;
                    } else if (!UtilString.esNumeric(nota)) {
                        notes[fila][col] = -2;
                    } else {
                        int valor = Integer.parseInt(nota);
                        if (valor < 0 || valor > 100) {
                            notes[fila][col] = -2;
                        } else {
                            notes[fila][col] = valor;
                        }
                    }
                }
            }
            fila++;
        }
        br.close();
        return notes;
    }

    public static int filaAlumne(String nomAlumne, String[] alumnes) {
    String nomNorm = UtilString.normalitzaText(UtilString.eliminarEspais(nomAlumne));
    for (int i = 0; i < alumnes.length; i++) {
        if (UtilString.normalitzaText(UtilString.eliminarEspais(alumnes[i])).equals(nomNorm)) {
            return i;
        }
    }
    return -1;
    }

    public static int columnaProva(String nomProva, String[] proves) {
    String provaNorm = UtilString.normalitzaText(UtilString.eliminarEspais(nomProva));
    for (int i = 0; i < proves.length; i++) {
        if (UtilString.normalitzaText(UtilString.eliminarEspais(proves[i])).equals(provaNorm)) {
            return i;
        }
    }
    return -1;
    }
}
