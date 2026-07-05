package FilesHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
//https://gemini.google.com/share/772b6ce0fa37
public class bufferedReader {
    public static void main(String[] args) {
        try(BufferedReader br=new BufferedReader(new InputStreamReader(System.in))){
            //Use buffer reader to read entire line
            //This read the whole line at once
            System.out.println(br.readLine());
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
        try(BufferedReader fr=new BufferedReader(new FileReader("C:\\Users\\rocki\\IdeaProjects\\DSA\\src\\FilesHandling\\notes.txt"))){
            if (fr.ready()){
                System.out.println(fr.readLine());
            }
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
