package progettoasd.json;

import java.io.IOException;
import java.nio.file.*;
import java.util.Map;
import org.json.simple.*;

public class WriteJSON {

    //Attributi:
    //Pathname in cui si deve salvare
    private final static String PATHNAME = "./src/progettoasd/savecode/huffmanCode.json";

    private JSONObject jsonObject;

    //Metodi:
    //Genera il JSON della codifica dei caratteri (Huffman)
    private JSONObject createVariableLengthCodesJSON(Map<Character, String> mapHuffmanCodes) {

        //Memorizzo quanti caratteri sono codificati
        int howManyCharacter = 0;

        JSONObject jsonObject = new JSONObject();

        //Creo un array di oggetti, necessario per la futura lettura
        JSONArray jsonArray = new JSONArray();

        //Creo i nodi di Huffman iniziali per ogni lettera con associata la frequenza
        for (Map.Entry<Character, String> entry : mapHuffmanCodes.entrySet()) {

            //Conterrà gli oggetti character e code
            JSONObject charAndcodeObject = new JSONObject();

            char character = entry.getKey();
            charAndcodeObject.put("character", "" + character);
            charAndcodeObject.put("code", entry.getValue());

            jsonArray.add(charAndcodeObject);
            howManyCharacter++;
        }

        jsonObject.put("numberCharacter", howManyCharacter);
        jsonObject.put("encode", jsonArray);

        return jsonObject;
    }

    //Converto l'oggetto JSON in String
    private String JSONtoString(JSONObject jsonObject) {
        return jsonObject.toJSONString();
    }

    //Metodo per creare un file contenente la codifica di Huffman dei caratteri
    //Restituisce true se la scrittura avviene con successo, sennò restituisce false
    //
    //NON bisogna preoccuparci se l'utente seleziona o no il path di output, perché questo metodo viene
    //chiamato solo se viene selezionato un path di output
    public boolean writeFile(Map<Character, String> mapHuffmanCodes, String textEncoded, String pathOutputFile) {
        //Creo il JSON
        jsonObject = new JSONObject();

        jsonObject.put("HuffmanCode", createVariableLengthCodesJSON(mapHuffmanCodes));
        //Genera il JSON del testo codificato (Huffman)
        jsonObject.put("textEncoded", textEncoded);

        //Converto il JSON in String
        String jsonString = JSONtoString(jsonObject);

        //Scrivo il file
        try {
            //
            //DA MODIFICARE IL PATHNAME, DEVE DECIDERLO L'UTENTE o NO??
            //
            Path path = Paths.get(pathOutputFile);
            //Path path = Paths.get(PATHNAME);
            Files.writeString(path, jsonString);
        } catch (IOException e) {
            return false;
        }

        return true;
    }//end metohd writeFile()

}//end class
