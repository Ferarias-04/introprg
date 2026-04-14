// Programa que llegeix alumnes d'un fitxer CSV i els cerca per nom o email
// segons un criteri passat per argument, sense distinció de majúscules ni accents.
// Fernanda Arias 14/4/2026

import java.io.*;

public class CercaAlumnes {

    static class Alumne {
        String nom;
        String email;
        int edat;
        boolean esOient;
        int[] notes;
    }

    public static Alumne construeixAlumne(String nom, String email,
                                          int edat, boolean esOient,
                                          int[] notes) {
        Alumne alumne = new Alumne();
        alumne.nom = nom;
        alumne.email = email;
        alumne.edat = edat;
        alumne.esOient = esOient;
        alumne.notes = notes;
        return alumne;
    }

    public static void mostraAlumne(Alumne alumne) {
        System.out.println("Alumne: " + alumne.nom);
        System.out.println("- email: " + alumne.email);
        System.out.println("- edat: " + alumne.edat);
        System.out.println("- és oïent: " + (alumne.esOient ? "Sí" : "No"));
        System.out.println("- notes: " + notesACsv(alumne.notes));
    }

    public static String alumneAString(Alumne alumne) {
        return String.format(
                "Alumne(nom: \"%s\", email: \"%s\", " +
                "edat: %d, esOient: %b, notes: {%s})",
                alumne.nom, alumne.email, alumne.edat, alumne.esOient,
                notesACsv(alumne.notes));
    }

    public static String notesACsv(int[] notes) {
        String resultat = "";
        for (int i = 0; i < notes.length; i++) {
            if (i > 0) resultat += ",";
            if (notes[i] == -1) {
                resultat += "NP";
            } else {
                resultat += notes[i];
            }
        }
        return resultat;
    }

    public static String alumneACsv(Alumne alumne) {
        return alumne.nom + "," + alumne.email + "," + alumne.edat + "," +
               alumne.esOient + "," + notesACsv(alumne.notes);
    }

    public static Alumne csvAAlumne(String csv) {
        String[] parts = csv.split(",");
        String nom = parts[0];
        String email = parts[1];
        int edat = Integer.parseInt(parts[2]);
        boolean esOient = parts[3].equals("true");
        int numNotes = parts.length - 4;
        int[] notes = new int[numNotes];
        for (int i = 0; i < numNotes; i++) {
            if (parts[4 + i].equals("NP")) {
                notes[i] = -1;
            } else {
                notes[i] = Integer.parseInt(parts[4 + i]);
            }
        }
        return construeixAlumne(nom, email, edat, esOient, notes);
    }

    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.out.println("Cal indicar un criteri de cerca.");
            return;
        }

        String criteri = UtilString.normalitzaText(args[0]);

        BufferedReader br = new BufferedReader(new FileReader("alumnes.csv"));
        br.readLine();
        boolean trobat = false;

        while (true) {
            String linia = br.readLine();
            if (linia == null) break;

            Alumne alumne = csvAAlumne(linia);

            String nomNorm = UtilString.normalitzaText(alumne.nom);
            String emailUsuari = alumne.email.split("@")[0];
            String emailNorm = UtilString.normalitzaText(emailUsuari);

            if (nomNorm.contains(criteri) || emailNorm.contains(criteri)) {
                mostraAlumne(alumne);
                trobat = true;
            }
        }

        br.close();

        if (!trobat) {
            System.out.println("No s'ha trobat cap alumne amb el criteri indicat.");
        }
    }
}
