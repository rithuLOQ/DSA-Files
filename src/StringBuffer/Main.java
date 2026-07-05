package StringBuffer;

import java.text.DecimalFormat;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        StringBuffer sb=new StringBuffer();
        StringBuffer sb1=new StringBuffer("Rithul");
        System.out.println(sb1.capacity());
        System.out.println();

        //This java class generates random float between 0-1 and it has many functions as well
        Random random=new Random();
        System.out.println(random.nextFloat());
        System.out.println();

        //This created class generates random character between a-z.
        System.out.println(randomGenerate.generate(26));
        System.out.println();

        //This Formats a value
        DecimalFormat decimalFormat=new DecimalFormat("0.000");
        System.out.println(decimalFormat.format(7.2));

        DecimalFormat decimalFormat1=new DecimalFormat("00.00");
        System.out.println(decimalFormat1.format(7.2));
    }
}
