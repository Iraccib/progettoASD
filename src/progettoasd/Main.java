package progettoasd;

import java.io.BufferedInputStream;
import progettoasd.binary.WriteBinary;
import progettoasd.binary.ReadBinary;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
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
    private static final boolean printStatistics = false;

    private static final boolean startWindows = false;

    //Se true i carratteri maiuscoli verranno convertiti in minuscoli
    private static boolean uppercase = false;

    public final static char SPECIAL_CHARACTER = '§';

    public final static int FILE_TEXT_LENGTH_MAX = 150000000;

    public static void main(String[] args) throws IOException {

        //True per utilizzare l'interfaccia grafica
        if (startWindows) {
            mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        } else {
            encodeExampleTest();
            decodeExampleTest();
            compareFiles();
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

            //Stampo il fattore di compressione
            double compressionFactor = (double) huffmanEncoding.getCipherText().length() / huffmanEncoding.getPlainTextBitLength();
            System.out.println("Fattore di compressione: " + compressionFactor);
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

        int fileEncoded = 0;

        //Inizializzazione tempo stimato
        double estimatedTime = Double.MAX_VALUE;

        for (int i = 0; i < numTest; i++) {
            for (int j = 0; j < listOfFiles.length; j++) {

                System.out.println("File codificati: " + fileEncoded + " di " + listOfFiles.length * numTest + ", Tempo stimato: " + estimatedTime / 1000000000 + " secondi");

                File inputFile = listOfFiles[j];

                HuffmanEncoding hfmEn = encode(inputFile);

                File outputFile = new File("../exampleTextEncoded/" + removeFileNameExtension(inputFile) + ".bin");

                writeBinary.writeBin(hfmEn.getHuffmanCodeMap(), hfmEn.getCipherText(), outputFile.getPath());

                long inputByte = inputFile.length();
                long outputByte = outputFile.length();

                //Fattore di compressione
                double compressionFactor = (double) inputByte / outputByte;

                //
                double cipherFactor = (double) (inputByte * 8) / hfmEn.getCipherText().length();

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

                fileEncoded++;

                //Formula per la stima del tempo rimanente
                estimatedTime = (double) ((System.nanoTime() - startTime) / fileEncoded) * (listOfFiles.length * numTest - fileEncoded);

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

        WriteTxt.writeTxt("../exampleTextResult/resEncode.csv", output.toString());

    }

    //Metodo usato per effettuare test di decodifica su un grande numero di file
    public static void decodeExampleTest() throws IOException {

        //Cartella dove risiedono i file da codificare
        File folder = new File("../exampleTextEncoded");

        //Lista dei file trovati nella cartella
        File[] listOfFiles = folder.listFiles();

        //Matrice dei risultati [numChar][random1TempoDecodifica][loremIpsumTempoDecodifica][promessiSposiTempoDecodifica][random94TempoDecodifica]
        double[][] resultValue = new double[listOfFiles.length / 4][5];

        //Inizializzazione della matrice dei risultati
        for (int i = 0; i < resultValue.length; i++) {
            for (int j = 0; j < resultValue[0].length; j++) {
                resultValue[i][j] = 0;
            }
        }

        //Numero di codifiche da effettuare su ogni file, utile per fare la media del tempo di codifica
        int numTest = 1;

        long startTime = System.nanoTime();

        int FileDecoded = 0;

        //Inizializzazione tempo stimato
        double estimatedTime = Double.MAX_VALUE;

        for (int i = 0; i < numTest; i++) {
            for (int j = 0; j < listOfFiles.length; j++) {

                System.out.println("File decodificati: " + FileDecoded + " di " + listOfFiles.length * numTest + ", Tempo stimato: " + estimatedTime / 1000000000 + " secondi");

                File inputFile = listOfFiles[j];

                HuffmanDecoding hfmDe = decode(inputFile.getPath());

                File outputFile = new File("../exampleTextDecoded/" + removeFileNameExtension(inputFile) + ".txt");

                WriteTxt.writeTxt(outputFile.getPath(), hfmDe.getPlainText());

                int outputByte = (int) outputFile.length();

                resultValue[j / 4][0] = outputByte;

                int fileType = Integer.parseInt(inputFile.getName().split("_")[1].substring(0, 1));

                //Salvo i risultati nella colonna corrispondente al file codificato
                switch (fileType) {
                    case 1:
                        //Colonna Random 1
                        resultValue[j / 4][1] += hfmDe.getTime();
                        break;
                    case 2:
                        //Colonna Lorem Ipsum
                        resultValue[j / 4][2] += hfmDe.getTime();
                        break;
                    case 3:
                        //Colonna Promessi Sposi
                        resultValue[j / 4][3] += hfmDe.getTime();
                        break;
                    case 4:
                        //Colonna Random94
                        resultValue[j / 4][4] += hfmDe.getTime();
                        break;

                }

                FileDecoded++;

                //Formula per la stima del tempo rimanente
                estimatedTime = (double) ((System.nanoTime() - startTime) / FileDecoded) * (listOfFiles.length * numTest - FileDecoded);

            }
        }

        //Costruzione del file .csv con i risultati
        StringBuilder output = new StringBuilder("");
        String separator = ";";

        output.append("numChar;random1TempoDecodifica;loremIpsumTempoDecodifica;promessiSposiTempoDecodifica;random94TempoDecodifica\n");

        for (int j = 0; j < resultValue.length; j++) {

            output.append(resultValue[j][0] + separator);

            for (int i = 1; i < resultValue[0].length; i++) {
                output.append(resultValue[j][i] / numTest + separator);
            }
            output.append("\n");

        }

        WriteTxt.writeTxt("../exampleTextResult/resDecode.csv", output.toString());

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

    public static void compareFiles() {
        //Cartella dove risiedono i file
        File folder = new File("../exampleTextDecoded");

        //Lista dei file trovati nella cartella
        File[] listOfFiles = folder.listFiles();

        for (int j = 0; j < listOfFiles.length; j++) {

            File temp = new File(listOfFiles[j].getPath().replace("exampleTextDecoded", "exampleText"));

            System.out.println("Sto confrontando " + listOfFiles[j].getPath() + " e " + temp.getPath());

            try {
                if (!fileEquals(listOfFiles[j], temp)) {
                    System.out.println(listOfFiles[j].getPath() + ", " + temp.getPath() + " non coincidono");
                    return;
                }
            } catch (IOException ex) {
            }

        }
        System.out.println("Tutti i file coincidono");
    }

    public static boolean fileEquals(File inputFile1, File inputFile2) throws IOException {

        try (
                BufferedReader br1 = new BufferedReader(new FileReader(inputFile1), BUFFER_SIZE); BufferedReader br2 = new BufferedReader(new FileReader(inputFile2), BUFFER_SIZE)) {

            long lineNumber = 1;
            String line1 = "", line2 = "";
            while ((line1 = br1.readLine()) != null) {
                line2 = br2.readLine();
                if (line2 == null || !line1.equals(line2)) {
                    return false;
                }
                lineNumber++;
            }
            if (br2.readLine() == null) {
                return true;
            } else {
                return false;
            }

        }
    }

    public static String removeFileNameExtension(File file) {
        String name = file.getName();
        return name.substring(0, name.length() - 4);
    }

}//end class
