package progettoasd.json;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.simple.*;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadJSON {

    //Attributi:
    public final static String PATHNAME = "./src/progettoasd/savecode/huffmanCode.json";

    private static Map<String, Character> mapHuffmanCodes;
    private static JSONParser parser = new JSONParser();
    private static JSONObject jsonObject;

    private static String cipherText;

    //Leggo lo stato dell'Inventario salvato nel file e ci costruisco un nuovo inventario
    private static void readHuffmanCode() {

        //La mappa è inverita rispetto al solito: <codice,carattere> uso il codice come chiave
        mapHuffmanCodes = new HashMap<>();

        JSONObject huffmanCodeJSONObject = (JSONObject) jsonObject.get("HuffmanCode");
        int howManyCharacter = ((Long) huffmanCodeJSONObject.get("numberCharacter")).intValue();

        JSONArray jsonArray = (JSONArray) huffmanCodeJSONObject.get("encode");

        //Scorro ogni oggetto di encode (che è proprio un array di (character, code))
        for (int i = 0; i < howManyCharacter; i++) {

            //Leggo lo stato (character, code) di ogni elemento salvato
            JSONObject elements = (JSONObject) jsonArray.get(i);

            //Leggo lo stato character
            char character = ((String) elements.get("character")).charAt(0);
            //Leggo lo stato code
            String code = (String) elements.get("code");

            //Mi salvo la codifica
            mapHuffmanCodes.put(code,character);

        }
    }

    private static void readCipherText() {
        cipherText = (String) jsonObject.get("cipherText");
    }

    //Metodo che legge il contenuto di un salvataggio
    public static boolean readFile() {
        //Prelevo il contenuto del file specificato da PATHNAME sottoforma di stringa e lo salvo in content
        String content;
        try {
            //
            //BISOGNA CAMBIARE IL PATHNAME con quello scelto dell'utente
            //
            Path filePath = Path.of(PATHNAME);
            content = Files.readString(filePath, StandardCharsets.UTF_8);
            jsonObject = (JSONObject) parser.parse(content);
        } catch (IOException | ParseException ex) {
            return false;
        }

        //Leggo lo stato del codice di Huffman
        readHuffmanCode();
        //Leggo il testo codificato
        readCipherText();

        System.out.println("\nTesto letto da file salvato, codice della classe ReadJSON.java:");

        for (Map.Entry<String, Character> entry : mapHuffmanCodes.entrySet()) {
            System.out.println(entry.getValue()+ ": " + entry.getKey() );
        }

        System.out.println("Testo letto: " + cipherText);

        return true; //Ritorna true se non riscontra errori

    }//end method readFile()

    //Restituisce la mappa di Huffman
    public Map<String, Character> getMapHuffmanCodes() {
        return mapHuffmanCodes;
    }

    //Restituisce il testo codificato
    public String getCipherText() {
        return cipherText;
    }

}//end class
