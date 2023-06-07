package progettoasd;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteTxt {

    public static void writeTxt(String pathOutputFile, String plainText) throws IOException {
        //Oggetto BufferedWriter per scrivere il file
        BufferedWriter writer = new BufferedWriter(new FileWriter(pathOutputFile));

        //Scrive il contenuto nel file
        writer.write(plainText);

        //Chiude il BufferedWriter per salvare effettivamente il file
        writer.close();

        //Feedback da cancellare
        System.out.println("File : " + pathOutputFile + " scritto con successo.");
    }
}
