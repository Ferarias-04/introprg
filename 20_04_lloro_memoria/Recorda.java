/*
    Fernanda Arias 10/03/2026
    Aquest programa utilitza el patró del lloro
    per recordar les paraules introduïdes per l'usuari,
    quan rep un text en blanc repeteix les paraules anteriorment
    mencionades.
*/

import java.io.*;
public class Recorda {
    public static void main(String[] args) throws IOException {

        String cami = "records.txt";
        processaEntrada(cami);
        System.out.println("D'acord");
        mostraRecords(cami);
        System.out.println("Adéu");
    }
    public static void processaEntrada(String cami) throws IOException {
        System.out.println("El lloro pregunta paraula:");
        String text = Entrada.readLine();
        FileWriter fw = new FileWriter(cami);
        BufferedWriter bw = new BufferedWriter(fw);
        while (!text.isEmpty()) {
           // System.out.println("El lloro pregunta paraula:");
           // text = Entrada.readLine();
            text = UtilString.eliminarEspais(text);
            if (!text.isEmpty()) {
                bw.write(text);
                bw.newLine();
                System.out.println("El lloro registra: " + text);
            }
            System.out.println("El lloro pregunta paraula:");
            text = Entrada.readLine();
        }
        bw.close();
        fw.close();
    }
    public static void mostraRecords(String cami) throws IOException {
        FileReader fr = new FileReader(cami);
        BufferedReader br = new BufferedReader(fr);
        String linia = br.readLine();
        if (linia == null) {
            System.out.println("El lloro no recorda res");
        }
        while(linia != null) {
            System.out.println("El lloro recorda: " + linia);
            linia = br.readLine();
        }
        fr.close();
        br.close();
    }
}

