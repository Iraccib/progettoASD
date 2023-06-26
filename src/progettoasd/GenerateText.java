package progettoasd;

import java.util.Random;

public class GenerateText {

    //Genera il testo casuale, in input riceve la lunghezza del testo desiderato e quante lettere differenti si devono usare
    public static String generateText(int targetStringLength, int numberDifferentLetter) {

        int leftLimit = 33; // character ' ' (space)
        int rightLimit = leftLimit + numberDifferentLetter -1; // -1 perché parto già da ' '
        
        boolean error = false;
        
        if(targetStringLength <= 0){
            //Testo troppo corto
            new PopUp().showPopUpErrorMessage("Aumenta la lunghezza del testo \n "
                    + "Stai richiedendo un testo con meno di 0 caratteri", "Lunghezza del testo errata");
            error = true;
        }
        
        if(targetStringLength > 2200000){
            //Testo troppo lungo
            new PopUp().showPopUpErrorMessage("Riduci la lunghezza del testo \n "
                    + "Stai richiedendo un testo con più di 2200000 caratteri", "Lunghezza del testo errata");
            error = true;
        }

        if (rightLimit > 126) {
            //Devo restituire errore, perchè ascii termina a 127
            new PopUp().showPopUpErrorMessage("Hai superato il numero di lettere differenti \n "
                    + "Il numero di lettere differenti massimo è 95", "Troppe lettere differenti");
            error = true;
        }else if(numberDifferentLetter < 1){
            new PopUp().showPopUpErrorMessage("Troppe poche lettere differenti \n "
                    + "Il numero minimo di lettere differenti è 1", "Poche lettere differenti");
            error = true;
        }
        
        if(error){
            return "Errore";
        }

        Random random = new Random();
        StringBuilder bufferText = new StringBuilder(targetStringLength);

        for (int i = 0; i < targetStringLength; i++) {
            //Genero un numero random che rappresenterà il carattere in ASCII (tra a e z)
            int randomLimitedInt = leftLimit + (int) (random.nextFloat() * (rightLimit - leftLimit + 1));
            //Converto il numero generato in un carattere, usando il codice di ASCII
            bufferText.append((char) randomLimitedInt);
        }

        //Restituisco il testo generato
        return bufferText.toString();
    }

}
