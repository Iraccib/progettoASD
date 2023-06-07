package progettoasd;

import java.util.Random;

public class GenerateText {

    public static String generateText(int targetStringLength, int numberDifferentLetter) {

        int leftLimit = 97; // letter 'a'
        int rightLimit = leftLimit + numberDifferentLetter -1; // -1 perché parto già da 'a'

        if (rightLimit > 122) {
            //Devo restituire errore, perchè 122 rappresenta il carattere z
        }

        Random random = new Random();
        StringBuilder bufferText = new StringBuilder(targetStringLength);

        for (int i = 0; i < targetStringLength; i++) {
            //Genero un numero random che rappresenterà il carattere in ASCII (tra a e z)
            int randomLimitedInt = leftLimit + (int) (random.nextFloat() * (rightLimit - leftLimit + 1));
            System.out.println("random.nextFloat(): "+ randomLimitedInt );
            //Converto il numero generato in un carattere, usando il codice di ASCII
            bufferText.append((char) randomLimitedInt);
        }
        
        System.out.println("TEsto: " + bufferText.toString());
        //Restituisco il testo generato
        return bufferText.toString();
    }

}
