package progettoasd;

import progettoasd.binary.WriteBinary;
import progettoasd.binary.ReadBinary;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import progettoasd.graphics.*;

public class Main {

    private static HuffmanEncoding huffmanEncoding = new HuffmanEncoding();
    private static HuffmanDecoding huffmanDecoding = new HuffmanDecoding();

    private static ReadBinary readBinary = new ReadBinary();
    private static WriteBinary writeBinary = new WriteBinary();

    private static MainWindow mainWindow;

    //True per stampare le informazioni riguardo codifica e decodifica
    private static final boolean printStatistics = false;

    private static final boolean startWindows = true;

    //Se true i carratteri maiuscoli verranno convertiti in minuscoli
    private static boolean uppercase = false;
    
    public final static char SPECIAL_CHARACTER = '§';

    public static void main(String[] args) throws IOException {

        //True per utilizzare l'interfaccia grafica
        if (startWindows) {
            mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        } else {
            encodeExampleTest();
            //encode(new File("./src/progettoasd/exampleText/loremIpsum/loremIpsum_2100001.txt"));
        }

    }

    //Avvia la codifica del file come input, convertendolo prima in stringa
    public static HuffmanEncoding encode(File inputFile) throws IOException {

        //Imposto un limite superiore di 2200000 Byte
        if (inputFile.length() > 2200000) {
            return null;
        }

        return encode(fileToString(inputFile));
    }

    //Si occupa di codificare con Huffman la stringa in input
    public static HuffmanEncoding encode(String inputStr) {

        //Imposto un limite superiore di 2200000 caratteri
        if (inputStr.getBytes().length > 2200000) {
            return null;
        }

        //Rimuovo eventuali spazi ad inizio e fine stringa
        inputStr = inputStr.strip();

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

            //Stampo il fattore di compressione
            double compressionFactor = (double) huffmanEncoding.getCipherTextBitLength() / huffmanEncoding.getPlainTextBitLength();
            System.out.println("Fattore di compressione: " + compressionFactor);
        }

        return huffmanEncoding;
    }

    public static void writeBin(Map<Character, String> mapHuffmanCodes, String cipherText, String pathOutputFile) throws IOException {
        writeBinary.writeBin(mapHuffmanCodes, cipherText, pathOutputFile);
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
        }

        return huffmanDecoding;
    }

    //Converto il contenuto del file in input come stringa
    private static String fileToString(File inputFile) throws IOException {
        StringBuilder textFile = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            //Leggo tutte le righe del file
            while ((line = br.readLine()) != null) {
                for (int i = 0; i < line.length(); i++) {
                    char character = line.charAt(i);
                    textFile.append(character);
                }
            }
        } catch (FileNotFoundException ex) {
            new PopUp().showPopUpErrorMessage("Il file non è stato trovato \n "
                    + "Prova con un altro file", "File non trovato");
        }
        return textFile.toString();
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

    public static void encodeExampleTest() throws IOException {
        File folder = new File("./src/progettoasd/exampleText/loremIpsum");
        File[] listOfFiles = folder.listFiles();

        StringBuilder output = new StringBuilder("");
        char separator = ';';

        System.nanoTime();

        for (int i = 0; i < 3; i++) {
            for (File inputFile : listOfFiles) {
                if (inputFile.isFile()) {

                    HuffmanEncoding hfmEn = encode(inputFile);

                    File outputFile = new File("./src/progettoasd/exampleTextEncoded/" + inputFile.getName() + ".bin");

                    writeBin(hfmEn.getHuffmanCodeMap(), hfmEn.getCipherText(), outputFile.getPath());

                    long inputByte = inputFile.length();
                    long outputByte = outputFile.length();

                    double compressionFactor = (double) outputByte / inputByte;
                    
                    if (i == 2){
                        //Salvare nomefile.txt,byteIniziali,byteFinali,tempoImpiegato (in millisecondi),fattoreCompressione
                        output.append(inputFile.getName() + separator + inputByte + separator + outputByte + separator + huffmanEncoding.getTime() + separator + compressionFactor + "\n");

                    }
                    
                }
                WriteTxt.writeTxt("./src/progettoasd/exampleTextResult/res.csv", output.toString());
            }
        }

    }

}//end class
