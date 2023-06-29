package progettoasd;

public class BitArray {

    private int length = 0;
    private boolean[] bitArray;

    public BitArray(int size) {
        bitArray = new boolean[size];
    }

    public void append(boolean value) {
        bitArray[length] = value;
        length++;
    }

    public void append(String value) {

        if (value.length() > 1) {

            char[] valueChar = value.toCharArray();

            for (int i = 0; i < valueChar.length; i++) {

                if (valueChar[i] == '1') {
                    append(true);
                } else {
                    append(false);
                }

            }
        } else {
            if (value.equals("1")) {
                append(true);
            } else {
                append(false);
            }
        }
    }
    
    public void append(byte value){
        
        for(int i = length; i < length + 8; i++){
            bitArray[i] = (value & (byte)(128 / Math.pow(2, i - length))) != 0;
        }
            
        length += 8;
    }
    
    public boolean getBit(int index){
        return bitArray[index];
    }

    public int length() {
        return length;
    }

    @Override
    public String toString() {

        StringBuilder output = new StringBuilder();
        for (int i = 0; i < length; i++) {

            if (bitArray[i]) {
                output.append("1");
            } else {
                output.append("0");
            }
        }
        return output.toString();
    }

    public BitArray getSubArray(int fromIndex, int toIndex) {

        BitArray temp = new BitArray(toIndex - fromIndex);

        for (int i = 0; i < toIndex - fromIndex; i++) {
            temp.append(bitArray[fromIndex + i]);
        }

        return temp;
    }

    public byte getByte(int index) {

        int value = 0;
        for (int i = 0; i < 8; ++i) {
            value = (value << 1) + (bitArray[i] ? 1 : 0);
        }
        return (byte) value;
    }
    
    public char getBitAsChar(int index) {
        
        if (getBit(index)){
            return '1';
        } else {
            return '0';
        }
    }
    
    public void setLength(int newLength) {
        length = newLength;
    }

}
