package clonable;

import java.util.Arrays;

public class Main {
        //the thrown exception should be mentioned in the declaration of main() because the prgm should know there is something which can throw some exception
        public static void main(String[] args) throws CloneNotSupportedException {
        Human rithul=new Human(19,"Rithul");
        Human twin=(Human) rithul.clone();

        System.out.println(twin.name);
        //https://gemini.google.com/share/4164779dc43c  scroll last for explanation
        twin.name="Kanna";
        System.out.println(rithul.name);
        System.out.println(twin.name);
        
        System.out.println(Arrays.toString(twin.arr));
        //Non primitives in clone points to same object. Hence if we try to change the any element inside the array of twin
        //the change reflects in rithul too.
        //but this is not the case in primitive data types and String
        twin.arr[0]=0;
        System.out.println(Arrays.toString(twin.arr));
        System.out.println(Arrays.toString(rithul.arr));

    }
}
