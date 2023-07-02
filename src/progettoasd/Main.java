package progettoasd;

import progettoasd.binary.WriteBinary;
import progettoasd.binary.ReadBinary;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import progettoasd.graphics.*;

public class Main {

    private static HuffmanEncoding huffmanEncoding = new HuffmanEncoding();
    private static HuffmanDecoding huffmanDecoding = new HuffmanDecoding();

    public static final int BUFFER_SIZE = 4 * (int) (Math.pow(1024, 2));

    private static ReadBinary readBinary = new ReadBinary();
    private static WriteBinary writeBinary = new WriteBinary();

    private static MainWindow mainWindow;

    //True per stampare le informazioni riguardo codifica e decodifica
    private static final boolean printStatistics = true;

    //False per eseguire i test
    //True per utilizzare l'interfaccia grafica
    private static final boolean startTestOrWindow = true;

    //Se true i carratteri maiuscoli verranno convertiti in minuscoli
    private static boolean uppercase = false;

    public final static char SPECIAL_CHARACTER = '§';

    public final static int FILE_TEXT_LENGTH_MAX = 150000000;

    public static void main(String[] args) throws IOException {

        //True per utilizzare l'interfaccia grafica
        if (startTestOrWindow) {
            mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        } else {
            Test.startTest();
        }

    }

    //Avvia la codifica del file come input, convertendolo prima in stringa
    public static HuffmanEncoding encode(File inputFile) throws IOException {

        //Imposto un limite superiore di 100000000 Byte
        if (inputFile.length() > FILE_TEXT_LENGTH_MAX) {
            return null;
        }

        return encode(fileToString(inputFile));
    }

    //Si occupa di codificare con Huffman la stringa in input
    public static HuffmanEncoding encode(String inputStr) {

        //Imposto un limite superiore di 100000000 caratteri
        if (inputStr.length() > FILE_TEXT_LENGTH_MAX) {
            return null;
        }

        //Verifica se bisogna comprimere i caratteri maiuscoli in minuscoli
        if (uppercase) {
            inputStr = inputStr.toLowerCase();
        }

        huffmanEncoding.encode(inputStr);

        //True per stampare le informazioni riguardo la codifica
        if (printStatistics) {
            //Stampo la tabella delle frequenze
            huffmanEncoding.printFrequencyTable();

            //Stampo la mappa della codifica di Huffman
            huffmanEncoding.printHuffmanCodeMap();

            //Stampo il testo codificato solo a fini di test
            System.out.println(huffmanEncoding.getCipherText());

            //Stampo il tempo di decodifica
            System.out.println("Tempo di codifica: " + huffmanEncoding.getTime() + " millisecondi");

            //Stampo il Rapporto tra PlainText e CipherText
            System.out.println("Rapporto PlainText/CipherText: " + huffmanEncoding.getPlainTextCipherTextRatio());
            
            //Salvo le statistiche in un file .csv
            saveStatisticsOnCsv(huffmanEncoding.getStatisticsAsCsv());
        }

        return huffmanEncoding;
    }

    //Avvia la decodifica del file come input, convertendolo prima in stringa
    public static HuffmanDecoding decode(String pathInputFile) {

        huffmanDecoding.decode(pathInputFile);

        //True per stampare le informazioni riguardo la decodifica
        if (printStatistics) {
            //Stampo la mappa della codifica di Huffman
            huffmanDecoding.printReversedHuffmanCodeMap();

            //Stampo il testo codificato
            System.out.println("Sequenza binaria: " + huffmanDecoding.getChipherText());

            //Stampo il tempo di codifica
            System.out.println("Tempo di decodifica: " + huffmanDecoding.getTime() + " millisecondi");
            
            //Salvo le statistiche in un file .csv
            saveStatisticsOnCsv(huffmanDecoding.getStatisticsAsCsv());
        }

        return huffmanDecoding;
    }

    //Converto il contenuto del file in input come stringa
    private static String fileToString(File inputFile) throws IOException {
        StringBuilder textFile = new StringBuilder((int) inputFile.length());

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile), BUFFER_SIZE)) {
            String line = "";
            //Leggo tutte le righe del file
            while ((line = br.readLine()) != null) {
                textFile.append(line);
                textFile.append("\n");
            }
           
        } catch (FileNotFoundException ex) {
            new PopUp().showPopUpErrorMessage("Il file non è stato trovato \n "
                    + "Prova con un altro file", "File non trovato");
        }

        return textFile.toString().substring(0, textFile.length() - 1);
    }

    public static long getFileBitSize(File file) {
        return file.length() * 8;
    }

    //Se impostato a true i caratteri maiuscoli verrano trasformati in minuscoli
    public static void setUppercase(boolean uppercase) {
        Main.uppercase = uppercase;
    }

    public static boolean getUppercase() {
        return uppercase;
    }
    
    private static void saveStatisticsOnCsv(String statistics){
        try {
            WriteTxt.writeTxt("statistics.csv", statistics);
        } catch (IOException ex) {
        }
    }
    
}//end class
