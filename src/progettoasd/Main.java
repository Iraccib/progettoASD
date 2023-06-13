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

        MainWindow wnd = new MainWindow();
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
        File folder = new File("./src/progettoasd/exampleText");
        File[] listOfFiles = folder.listFiles();

        for (int i = 0; i < listOfFiles.length; i++) {
            File file = listOfFiles[i];
            if (file.isFile()) {
                System.out.println("File " + file.getName());
                
                //tempo t1
                HuffmanEncoding hfmEn = encode(file);
                //tempo t = now - t1
                
                writeBin(hfmEn.getHuffmanCodeMap(), hfmEn.getCipherText(), folder.getPath() + "Encoded/" + file.getName()+".bin");
                
                //Salvare nomefile.txt,bitIniziali,bitFinali,tempoImpiegato,fattoreCompressione\n in /exampleTextResult/res.csv
                
            }
        }
    }

}//end class
