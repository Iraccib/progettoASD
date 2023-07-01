package progettoasd;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import progettoasd.binary.*;

public class Test {
    
    private static WriteBinary writeBinary = new WriteBinary();
    
    //Cartella dove risiedono i file da codificare
    private static final String exampleTextFolderPath = "./src/progettoasd/exampleText";
    
    //Cartella dove risiedono i file da decodificare
    private static final String exampleTextEncodedFolderPath = "./src/progettoasd/exampleTextEncoded";
    
    private static final String exampleTextResultFolderPath = "./src/progettoasd/exampleTextResult";
    
    private static final String exampleTextDecodedFolderPath = "./src/progettoasd/exampleTextDecoded";
    
    //Numero di codifiche e decodifiche da effettuare su ogni file, utile per fare la media del tempo di codifica
    private static final int NUM_TEST = 10;
    
    public static void startTest(){
        
        try {
            encodeExampleTest();
            decodeExampleTest();
            compareFiles();
        } catch (IOException ex) {
        }
    }
    
        //Metodo usato per effettuare test di codifica su un grande numero di file
    public static void encodeExampleTest() throws IOException {
        
        File exampleTestFolder = new File(exampleTextFolderPath);

        //Lista dei file trovati nella cartella
        File[] listOfFiles = exampleTestFolder.listFiles();

        //Matrice dei risultati [numChar][tempoCodifica][fattoreCompressione][rapportoPlainCipher] * 4
        double[][] resultValue = new double[listOfFiles.length / 4][13];

        //Inizializzazione della matrice dei risultati
        for (int i = 0; i < resultValue.length; i++) {
            for (int j = 0; j < resultValue[0].length; j++) {
                resultValue[i][j] = 0;
            }
        }

        long startTime = System.nanoTime();

        int fileEncoded = 0;

        //Inizializzazione tempo stimato
        double estimatedTime = Double.MAX_VALUE;

        for (int i = 0; i < NUM_TEST; i++) {
            for (int j = 0; j < listOfFiles.length; j++) {

                System.out.println("File codificati: " + fileEncoded + " di " + listOfFiles.length * NUM_TEST + ", Tempo stimato: " + estimatedTime / 1000000000 + " secondi");

                File inputFile = listOfFiles[j];

                HuffmanEncoding hfmEn = Main.encode(inputFile);

                File outputFile = new File(exampleTextEncodedFolderPath + "/" + removeFileNameExtension(inputFile) + ".bin");

                writeBinary.writeBin(hfmEn, outputFile.getPath());
                
                long inputByte = inputFile.length();
                long outputByte = outputFile.length();

                //Fattore di compressione
                double compressionFactor = (double) inputByte / outputByte;

                //Rapporto tra testo in chiaro e testo cifrato
                double plainCipherRatio = (double) (inputByte * 8) / hfmEn.getCipherText().length();

                resultValue[j / 4][0] = inputByte;

                int fileType = Integer.parseInt(inputFile.getName().split("_")[1].substring(0, 1));

                //Salvo i risultati nella colonna corrispondente al file codificato
                switch (fileType) {
                    case 1:
                        //Colonna Random 1
                        resultValue[j / 4][1] += hfmEn.getTime();
                        resultValue[j / 4][2] += compressionFactor;
                        resultValue[j / 4][3] += plainCipherRatio;
                        break;
                    case 2:
                        //Colonna Lorem Ipsum
                        resultValue[j / 4][4] += hfmEn.getTime();
                        resultValue[j / 4][5] += compressionFactor;
                        resultValue[j / 4][6] += plainCipherRatio;
                        break;
                    case 3:
                        //Colonna Promessi Sposi
                        resultValue[j / 4][7] += hfmEn.getTime();
                        resultValue[j / 4][8] += compressionFactor;
                        resultValue[j / 4][9] += plainCipherRatio;
                        break;
                    case 4:
                        //Colonna Random94
                        resultValue[j / 4][10] += hfmEn.getTime();
                        resultValue[j / 4][11] += compressionFactor;
                        resultValue[j / 4][12] += plainCipherRatio;
                        break;

                }

                fileEncoded++;

                //Formula per la stima del tempo rimanente
                estimatedTime = (double) ((System.nanoTime() - startTime) / fileEncoded) * (listOfFiles.length * NUM_TEST - fileEncoded);

            }
        }

        //Costruzione del file .csv con i risultati
        StringBuilder output = new StringBuilder("");
        String separator = ";";

        output.append("numChar;r1t;r1c;r1pcr;lit;lic;lipcr;pst;psc;pspcr;r94t;r94c;r94pcr;\n");

        for (int j = 0; j < resultValue.length; j++) {

            output.append(resultValue[j][0] + separator);

            for (int i = 1; i < resultValue[0].length; i++) {
                output.append(resultValue[j][i] / NUM_TEST + separator);
            }
            output.append("\n");

        }

        WriteTxt.writeTxt(exampleTextResultFolderPath + "/resEncode.csv", output.toString());

    }

    //Metodo usato per effettuare test di decodifica su un grande numero di file
    public static void decodeExampleTest() throws IOException {
        
        File exampleTestEncodedFolder = new File(exampleTextEncodedFolderPath);

        //Lista dei file trovati nella cartella
        File[] listOfFiles = exampleTestEncodedFolder.listFiles();

        //Matrice dei risultati [numChar][random1TempoDecodifica][loremIpsumTempoDecodifica][promessiSposiTempoDecodifica][random94TempoDecodifica]
        double[][] resultValue = new double[listOfFiles.length / 4][5];

        //Inizializzazione della matrice dei risultati
        for (int i = 0; i < resultValue.length; i++) {
            for (int j = 0; j < resultValue[0].length; j++) {
                resultValue[i][j] = 0;
            }
        }

        long startTime = System.nanoTime();

        int FileDecoded = 0;

        //Inizializzazione tempo stimato
        double estimatedTime = Double.MAX_VALUE;

        for (int i = 0; i < NUM_TEST; i++) {
            for (int j = 0; j < listOfFiles.length; j++) {

                System.out.println("File decodificati: " + FileDecoded + " di " + listOfFiles.length * NUM_TEST + ", Tempo stimato: " + estimatedTime / 1000000000 + " secondi");

                File inputFile = listOfFiles[j];
                
                long t1 = System.nanoTime();

                HuffmanDecoding hfmDe = Main.decode(inputFile.getPath());

                File outputFile = new File(exampleTextDecodedFolderPath + "/" + removeFileNameExtension(inputFile) + ".txt");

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
                estimatedTime = (double) ((System.nanoTime() - startTime) / FileDecoded) * (listOfFiles.length * NUM_TEST - FileDecoded);

            }
        }

        //Costruzione del file .csv con i risultati
        StringBuilder output = new StringBuilder("");
        String separator = ";";

        output.append("numChar;random1TempoDecodifica;loremIpsumTempoDecodifica;promessiSposiTempoDecodifica;random94TempoDecodifica;\n");

        for (int j = 0; j < resultValue.length; j++) {

            output.append(resultValue[j][0] + separator);

            for (int i = 1; i < resultValue[0].length; i++) {
                output.append(resultValue[j][i] / NUM_TEST + separator);
            }
            output.append("\n");

        }

        WriteTxt.writeTxt(exampleTextResultFolderPath + "/resDecode.csv", output.toString());

    }

    //Metodo per generare file con testo random
    public static void generateRandomFile() throws IOException {

        for (int j = 1; j <= 100000000; j *= 10) {
            for (int i = 1; i < 10; i++) {
                String outputStr = GenerateText.generateText(i * j, 94);
                WriteTxt.writeTxt(exampleTextFolderPath + "/random2/" + i * j + "_4.txt", outputStr);
            }
        }
    }

    //Metodo per verificare che i file decodificati corrispondano ai file originali. Questo metodo si blocca non appena rileva 2 file diversi.
    public static void compareFiles() {
        //Cartella dove risiedono i file
        File folder = new File(exampleTextDecodedFolderPath);

        //Lista dei file trovati nella cartella
        File[] listOfFiles = folder.listFiles();

        for (int j = 0; j < listOfFiles.length; j++) {

            File temp = new File(listOfFiles[j].getPath().replace("exampleTextDecoded", "exampleText"));

            System.out.println("Sto confrontando " + listOfFiles[j].getPath() + " e " + temp.getPath());

            try {
                if (!fileEquals(listOfFiles[j], temp)) {
                    
                    //Rilevati 2 file diversi
                    System.out.println(listOfFiles[j].getPath() + ", " + temp.getPath() + " non coincidono");
                    return;
                }
            } catch (IOException ex) {
            }

        }
        System.out.println("Tutti i file coincidono");
    }

    //Metodo per confrontare 2 file di testo
    public static boolean fileEquals(File inputFile1, File inputFile2) throws IOException {

        try (
                BufferedReader br1 = new BufferedReader(new FileReader(inputFile1), Main.BUFFER_SIZE); BufferedReader br2 = new BufferedReader(new FileReader(inputFile2), Main.BUFFER_SIZE)) {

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

    //Rimuove l'estensione dal nome di un file
    public static String removeFileNameExtension(File file) {
        String name = file.getName();
        return name.substring(0, name.length() - 4);
    }
    
}
