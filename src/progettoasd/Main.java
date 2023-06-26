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

    public static final int BUFFER_SIZE = 4 * (int) (Math.pow(1024, 2));

    private static ReadBinary readBinary = new ReadBinary();
    private static WriteBinary writeBinary = new WriteBinary();

    private static MainWindow mainWindow;

    //True per stampare le informazioni riguardo codifica e decodifica
    private static final boolean printStatistics = false;

    private static final boolean startWindows = false;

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
            //encode(new File("./exampleText/promessiSposi_100000000.txt"));
        }

    }

    //Avvia la codifica del file come input, convertendolo prima in stringa
    public static HuffmanEncoding encode(File inputFile) throws IOException {

        //Imposto un limite superiore di 100000000 Byte
        if (inputFile.length() > 110000000) {
            return null;
        }

        return encode(fileToString(inputFile));
    }

    //Si occupa di codificare con Huffman la stringa in input
    public static HuffmanEncoding encode(String inputStr) {

        //Imposto un limite superiore di 100000000 caratteri
        if (inputStr.length() > 100000000) {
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

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile), BUFFER_SIZE)) {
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

    //Metodo usato per effettuare test di codifica su un grande numero di file
    public static void encodeExampleTest() throws IOException {

        //Cartella dove risiedono i file da codificare
        File folder = new File("../exampleText");

        //Lista dei file trovati nella cartella
        File[] listOfFiles = folder.listFiles();

        //Matrice dei risultati [numChar][random1TempoCodifica][random1Compressione][loremIpsumTempoCodifica][loremIpsumCompressione][promessiSposiTempoCodifica][promessiSposiCompressione][random94TempoCodifica][random94Compressione]
        double[][] resultValue = new double[listOfFiles.length / 4][9];

        //Inizializzazione della matrice dei risultati
        for (int i = 0; i < resultValue.length; i++) {
            for (int j = 0; j < resultValue[0].length; j++) {
                resultValue[i][j] = 0;
            }
        }

        //Numero di codifiche da effettuare su ogni file, utile per fare la media del tempo di codifica
        int numTest = 1;

        long startTime = System.nanoTime();

        int fileComplete = 0;

        //Inizializzazione tempo stimato
        double estimatedTime = Double.MAX_VALUE;

        for (int i = 0; i < numTest; i++) {
            for (int j = 0; j < listOfFiles.length; j++) {

                System.out.println("File completati: " + fileComplete + " di " + listOfFiles.length * numTest + ", Tempo stimato: " + estimatedTime / 1000000000 + " secondi");

                File inputFile = listOfFiles[j];

                HuffmanEncoding hfmEn = encode(inputFile);

                File outputFile = new File("../exampleTextEncoded/" + inputFile.getName() + ".bin");

                writeBin(hfmEn.getHuffmanCodeMap(), hfmEn.getCipherText(), outputFile.getPath());

                long inputByte = inputFile.length();
                long outputByte = outputFile.length();

                //Fattore di compressione
                double compressionFactor = (double) inputByte / outputByte;

                //
                double cipherFactor = (double) (inputByte * 8) / hfmEn.getCipherTextBitLength();

                resultValue[j / 4][0] = inputByte;

                int fileType = Integer.parseInt(inputFile.getName().split("_")[1].substring(0, 1));

                //Salvo i risultati nella colonna corrispondente al file codificato
                switch (fileType) {
                    case 1:
                        //Colonna Random 1
                        resultValue[j / 4][1] += hfmEn.getTime();
                        resultValue[j / 4][2] += compressionFactor;
                        break;
                    case 2:
                        //Colonna Lorem Ipsum
                        resultValue[j / 4][3] += hfmEn.getTime();
                        resultValue[j / 4][4] += compressionFactor;
                        break;
                    case 3:
                        //Colonna Promessi Sposi
                        resultValue[j / 4][5] += hfmEn.getTime();
                        resultValue[j / 4][6] += compressionFactor;
                        break;
                    case 4:
                        //Colonna Random94
                        resultValue[j / 4][7] += hfmEn.getTime();
                        resultValue[j / 4][8] += compressionFactor;
                        break;

                }
                
                fileComplete++;
                
                //Formula per la stima del tempo rimanente
                estimatedTime = (double) ((System.nanoTime() - startTime) / fileComplete) * (listOfFiles.length * numTest - fileComplete);
            }
        }

        //Costruzione del file .csv con i risultati
        StringBuilder output = new StringBuilder("");
        String separator = ";";

        output.append("numChar;random1TempoCodifica;random1Compressione;loremIpsumTempoCodifica;loremIpsumCompressione;promessiSposiTempoCodifica;promessiSposiCompressione;random94TempoCodifica;random94Compressione\n");

        for (int j = 0; j < resultValue.length; j++) {

            output.append(resultValue[j][0] + separator);

            for (int i = 1; i < resultValue[0].length; i++) {
                output.append(resultValue[j][i] / numTest + separator);
            }
            output.append("\n");

        }

        WriteTxt.writeTxt("../exampleTextResult/res.csv", output.toString());

    }

    //Funzione per generare file con testo random
    public static void generateRandomFile() throws IOException {

        for (int j = 1; j <= 100000000; j *= 10) {
            for (int i = 1; i < 10; i++) {
                String outputStr = GenerateText.generateText(i * j, 94);
                WriteTxt.writeTxt("../exampleText/random2/" + i * j + "_4.txt", outputStr);
            }
        }
    }

}//end class
