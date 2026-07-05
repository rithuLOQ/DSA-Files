package FilesHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class fileReader {
    public static void main(String[] args) throws FileNotFoundException {
        try (FileReader fr=new FileReader("C:\\Users\\rocki\\IdeaProjects\\DSA\\src\\FilesHandling\\notes.txt")){
            while (fr.ready()){
                int letter=fr.read();
                System.out.println((char) letter);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
