package FilesHandling;

import java.io.IOException;
import java.io.InputStreamReader;
/*
 An InputStreamReader is a bridge from byte streams to character streams:
 It reads bytes and decodes them into characters using a specified charset.
 */
public class inputStreamReader {
    public static void main(String[] args) throws IOException {
        try(InputStreamReader ist=new InputStreamReader(System.in)) {
            System.out.print("My Name is : ");
            //Reads the input one-by-one. Stores the ASCII value of that
            int letters=ist.read();
            while (ist.ready()){
                //Char is mentioned because the ASCII value of the input character is stored.
                System.out.println((char)letters);
                letters= ist.read();
            }
            //Once you close an input stream object, it is dead and cannot be reused or reopened.
            // If you try to use ist to read data after it has been closed,
            // Java will immediately throw an IOException (specifically, it usually says "Stream closed").
            ist.close();

            //Using this returns exception msg
            //int l=ist.read();
            System.out.println();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
