package Recursion.stringVdo;
//pg 62
public class skipCharacter {
    //This program is written to ignore the character 'a' from a string
    //This creates a new Object for every recursion call
    static void skip(String process,String unProcess){
        //If the unprocess is empty then print the process
        //Because unprocess becomes empty when the process gets completed you can see in pg 62
        if (unProcess.isEmpty()){
            System.out.println(process);
            return;
        }
        //Pick is variable that stores the first element(r from rithul) from the unprocessed string
        char pick=unProcess.charAt(0);
        //checks if the pick variable is 'a'
        if (pick=='a'){
            //if the character is 'a'. then keep the process as it is but ignore the starting character 'a' from the
            //unprocessed variable. StringName.substring(n) creates a substring object from the n index of the string mentioned in string name
            //Here we use 1 because in zeroth index we have the character 'a'
            skip(process,unProcess.substring(1));
        }
        else {
            //If it is not 'a' then add the character to the processed variable and create a substring from index 1 of unprocessed variable
            skip(process+pick,unProcess.substring(1));
        }
    }
    static String skip(String unProcessed){
        //if the string is empty then return empty
        if (unProcessed.isEmpty()){
            return "";
        }
        //Pick is variable that stores the first element(r from rithul) from the unprocessed string
        char pick=unProcessed.charAt(0);
        if (pick=='a'){
            //if the character is 'a' then skip and move to the next index
            return skip(unProcessed.substring(1));
        }
        else {
            //if the character is not 'a' then
            //character + (check the upcoming characters)
            return pick+skip(unProcessed.substring(1));
        }
    }
    //Here we skip an entire word
    static String skipString(String unProcessed){
        if (unProcessed.isEmpty()){
            return "";
        }
        if (unProcessed.startsWith("rithul")){
            return skipString(unProcessed.substring(6));
        }
        else {
            //return s+[check remaining]
            //return v+[check remaining]
            //so on..
            return unProcessed.charAt(0)+skipString(unProcessed.substring(1));
        }
    }


    public static void main(String[] args) {
        String input="Kanna";
        skip("",input);
        System.out.println(skip(input));
        String n="svrithulkanna";
        System.out.println(skipString(n));
    }
}
