package StringBuffer;

import java.util.Random;

public class randomGenerate {
    public randomGenerate() {
    }

    public static String generate(int size){
        Random random=new Random();
        StringBuffer str=new StringBuffer(size);
        for (int i = 0; i < size; i++) {
            int randomChar=(int) (97 + 26 * random.nextFloat());
            str.append((char) randomChar);
        }
        return str.toString();
    }
}
