package progettoasd;

import java.util.Vector;

public class BitArray extends Vector<Boolean>{
    
     public BitArray(){
         super();
    }
    
    public BitArray(int size){
        super(size);
    }

    public void append(boolean value) {
        super.add(value);
    }
    
    public int length(){
        return this.size();
    }

    public void append(String stringBitArray) {

        char[] charBitArray = stringBitArray.toCharArray();

        for (int i = 0; i < charBitArray.length; i++) {
            if (charBitArray[i] == '1') {
                this.append(true);
            } else {
                this.append(false);
            }
        }

    }
    
     @Override
    public String toString(){
        if (this.length() > 0){
            
            char[] outputChar = new char[length()];
            
            for (int i = 0; i < length(); i++) {
                
                if (this.get(i)){
                    outputChar[i] = '1';
                } else {
                    outputChar[i] = '0';
                }
            }
            
            return String.valueOf(outputChar);
            
        } else {
            return null;
        }
    }

}
