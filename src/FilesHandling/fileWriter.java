package FilesHandling;

import java.io.FileWriter;
import java.io.IOException;

public class fileWriter {
    public static void main(String[] args) throws IOException {
        try(FileWriter fw=new FileWriter("C:\\Users\\rocki\\IdeaProjects\\DSA\\src\\FilesHandling\\notes.txt",true)) {
            fw.write(" I am Rithul");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


    }
}
