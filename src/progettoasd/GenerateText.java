package progettoasd;

import java.util.Random;

public class GenerateText {

    //Genera il testo casuale, in input riceve la lunghezza del testo desiderato e quante lettere differenti si devono usare
    public static String generateText(int targetStringLength, int numberDifferentLetter) {

        int leftLimit = 97; // letter 'a'
        int rightLimit = leftLimit + numberDifferentLetter -1; // -1 perché parto già da 'a'
        
        boolean error = false;
        
        if(targetStringLength <= 0){
            //Devo restituire errore, perchè 122 rappresenta il carattere z
            new PopUp().showPopUpErrorMessage("Aumenta la lunghezza del testo \n "
                    + "Stai richiedendo un testo con meno di 0 caratteri", "Lunghezza del testo errata");
            error = true;
        }

        if (numberDifferentLetter > 25) {
            //Devo restituire errore, perchè il 25° carattere rappresenta z
            new PopUp().showPopUpErrorMessage("Hai superato il numero di lettere differenti \n "
                    + "Il numero di lettere differenti massimo è 25", "Troppe lettere differenti");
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
