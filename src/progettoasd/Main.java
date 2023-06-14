package progettoasd;

import progettoasd.binary.WriteBinary;
import progettoasd.binary.ReadBinary;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

public class Main {

    private static HuffmanEncoding huffmanEncoding = new HuffmanEncoding();
    private static HuffmanDecoding huffmanDecoding = new HuffmanDecoding();

    private static ReadBinary readBinary = new ReadBinary();
    private static WriteBinary writeBinary = new WriteBinary();

    public static void main(String[] args) throws IOException {

        //MainWindow wnd = new MainWindow();
        encodeExampleTest();
        //wnd.setVisible(true);

    }

    //Avvia la codifica del file come input, convertendolo prima in stringa
    public static HuffmanEncoding encode(File inputFile) throws IOException {
        return encode(fileToString(inputFile));
    }

    //Si occupa di codificare con Huffman la stringa in input
    public static HuffmanEncoding encode(String inputStr) {

        //Rimuovo eventuali spazi ad inizio e fine stringa
        inputStr = inputStr.strip();

        huffmanEncoding.encode(inputStr);

        //Stampo il testo codificato solo a fini di test
        System.out.println(huffmanEncoding.getCipherText());

        return huffmanEncoding;
    }

    public static void writeBin(Map<Character, String> mapHuffmanCodes, String cipherText, String pathOutputFile) throws IOException {
        writeBinary.writeBin(mapHuffmanCodes, cipherText, pathOutputFile);
    }

    //Avvia la decodifica del file come input, convertendolo prima in stringa
    public static HuffmanDecoding decode(String pathInputFile) {

        huffmanDecoding.decode(pathInputFile);

        return huffmanDecoding;
    }

    //Converto il contenuto del file in input come stringa
    private static String fileToString(File inputFile) throws IOException {
        StringBuilder textFile = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            //Leggo tutte le righe del file
            while ((line = br.readLine()) != null) {
                if (!OptionWindow.getStatusUppercase()) {
                    //Converto tutti i caratteri in minuscolo per ignorarne le differenze tra Maiuscolo/minuscolo
                    line = line.toLowerCase();
                }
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

    public static void encodeExampleTest() throws IOException {
        File folder = new File("./src/progettoasd/exampleText/loremIpsum");
        File[] listOfFiles = folder.listFiles();

        StringBuilder output = new StringBuilder("");
        char separator = ';';
        
        System.out.println(System.nanoTime());
        
        for (int i = 0; i < listOfFiles.length; i++) {
            File inputFile = listOfFiles[i];
            if (inputFile.isFile()) {
                System.out.println("File " + inputFile.getName());
                
                long startTime = System.nanoTime();
                HuffmanEncoding hfmEn = encode(inputFile);
                
                //Tempo impiegato per la codifica in nanosecondi
                long endTime = System.nanoTime();
                long time = endTime - startTime;
                
                File outputFile = new File("./src/progettoasd/exampleTextEncoded/" + inputFile.getName()+".bin");
                
                writeBin(hfmEn.getHuffmanCodeMap(), hfmEn.getCipherText(), outputFile.getPath());
                
                long inputByte = inputFile.length();
                long outputByte = outputFile.length();
                
                double compressionFactor = (double) outputByte/inputByte;
                
                //Salvare nomefile.txt,byteIniziali,byteFinali,tempoImpiegato (in nanosecondi),fattoreCompressione
                output.append(inputFile.getName() + separator + inputByte + separator + outputByte + separator + time + separator + compressionFactor + "\n");
                
            }
            WriteTxt.writeTxt("./src/progettoasd/exampleTextResult/res.csv", output.toString());
        }
    }

}//end class
