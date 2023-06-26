package progettoasd;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class WriteTxt {

    public static void writeTxt(String pathOutputFile, String text) throws IOException {
        //Oggetto BufferedWriter per scrivere il file
        BufferedWriter writer = new BufferedWriter(new FileWriter(pathOutputFile), Main.BUFFER_SIZE);

        //Scrive il contenuto nel file
        writer.write(text);

        //Chiude il BufferedWriter per salvare effettivamente il file
        writer.close();
    }
}
