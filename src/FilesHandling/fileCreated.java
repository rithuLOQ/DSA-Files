package FilesHandling;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class fileCreated {
    public static void main(String[] args) {
        File file=new File("C:\\Users\\rocki\\IdeaProjects\\DSA\\src\\FilesHandling\\example.txt");
        try(FileWriter fw=new FileWriter("C:\\Users\\rocki\\IdeaProjects\\DSA\\src\\FilesHandling\\example.txt",true)) {
            fw.write("This is the File created in the code itself");

        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
        try(FileReader fr=new FileReader("C:\\Users\\rocki\\IdeaProjects\\DSA\\src\\FilesHandling\\example.txt")){
            while (fr.ready()){
                int letters= fr.read();
                System.out.println((char) letters);
            }
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
