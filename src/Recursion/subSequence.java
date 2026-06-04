package Recursion;
//https://youtu.be/gdifkIwCJyg?si=jfmG6E5nrzjAORBe
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class subSequence {
    //This program gives all the possible subsets of the string
    public static void subset(String processed,String unprocessed){
        //this will run once the string reached its end index
        if (unprocessed.isEmpty()){
            System.out.println(processed);
            return;
        }
        //mainChar takes the char at 0 because in each function call the string is shortened from front
        char mainChar=unprocessed.charAt(0);
        //this function call takes the 1st character and add with previous one
        subset(processed+mainChar,unprocessed.substring(1));
        //this function call doesn't takes the 1st character and add with previous one. instead it just skips it
        subset(processed,unprocessed.substring(1));
    }

    //Subset with arrayList
    static ArrayList<String> subsets=new ArrayList<>();
    public static ArrayList<String> subsetArray(String processed,String unprocessed){
        //this will run once the string reached its end index
        if (unprocessed.isEmpty()){
            subsets.add(processed);
            return subsets;
        }
        //mainChar takes the char at 0 because in each function call the string is shortened from front
        char mainChar=unprocessed.charAt(0);
        //this function call takes the 1st character and add with previous one
        subsetArray(processed+mainChar,unprocessed.substring(1));
        //this function call doesn't takes the 1st character and add with previous one. instead it just skips it
        subsetArray(processed,unprocessed.substring(1));
        return subsets;
    }
    //Arraylist as a argument
    public static ArrayList<String> subsetArrayArg(String processed,String unprocessed,ArrayList<String> sub){
        //this will run once the string reached its end index
        if (unprocessed.isEmpty()){
            sub.add(processed);
            return sub;
        }
        //mainChar takes the char at 0 because in each function call the string is shortened from front
        char mainChar=unprocessed.charAt(0);
        //this function call takes the 1st character and add with previous one
        subsetArrayArg(processed+mainChar,unprocessed.substring(1),sub);
        //this function call doesn't takes the 1st character and add with previous one. instead it just skips it
        subsetArrayArg(processed,unprocessed.substring(1),sub);
        return sub;
    }
    public static ArrayList<String> subsetArrayLoc(String processed,String unprocessed){
        //this will run once the string reached its end index
        if (unprocessed.isEmpty()){
            //Here we are using a Arraylist to return the last value because the return type is arraylist
            ArrayList<String> last=new ArrayList<>();
            last.add(processed);
            return last;
        }
        char mainChar=unprocessed.charAt(0);
        //It adds the value of each function call.
        // In tree, left side of tree always adds the character with existing ones
        ArrayList<String> left = subsetArrayLoc(processed+mainChar,unprocessed.substring(1));
        // In tree, Right side of tree always skips the character with existing ones Check pg 63 in notebook
        ArrayList<String> right = subsetArrayLoc(processed,unprocessed.substring(1));
        left.addAll(right);
        return left;
    }
    //https://leetcode.com/problems/subsets/description/
    //In all the previous function, we got the subset only by using the recursion concept
    //But here we dont use any recursion but only iteration
    public static List<List<Integer>> subsetInIteration(int[] arr){
        //outer array is the one that contains the previous full array refer pg 63
        List<List<Integer>> outer=new ArrayList<>();
        //initially the outer array has null array
        outer.add(new ArrayList<>());
        //taking the element of the array to get added in the inner array
        for(int list:arr){
            //size of inner array is the number of sub array of previous iteration
            int n = outer.size();
            //n number of inner sub arrays are created
            for (int i=0;i<n;i++){
                //since the previous elements of the outer arrays should also be considered in the new iteration
                //inner array contains the elements of outer array by outer.get(i)
                //By passing outer.get(i) directly into the constructor new ArrayList<>(...), Java performs an element-by-element copy.
                //It loops through the old list, grabs all the individual integers inside it, and copies them into the brand-new inner list.
                List<Integer> inner =new ArrayList<>(outer.get(i));
                //adding the elements in the inner sub array
                inner.add(list);
                //adding those sub arrays to main outer array
                outer.add(inner);
            }
        }
        return outer;
    }
    //refer page 64
    //Removing the duplicates
    //https://leetcode.com/problems/subsets-ii/submissions/1962961573/
    public static List<List<Integer>> subsetDuplicate(int[] arr){
        //sort the array to remove the duplicates by keeping them next to each other
        Arrays.sort(arr);
        List<List<Integer>> outer=new ArrayList<>();
        outer.add(new ArrayList<>());
        //Tracks the newly created arrays
        int start=0;
        int end=0;
        for(int j=0;j<arr.length;j++){
            //initially take start=0 to start from 1st
            start=0;
            if (j>0 && arr[j]==arr[j-1]){
                //if the duplicate is found then skip
                start=end+1;
            }
            end=outer.size()-1;
            int n = outer.size();
            for (int i=start;i<n;i++){
                List<Integer> inner =new ArrayList<>(outer.get(i));
                inner.add(arr[j]);
                outer.add(inner);
            }
        }
        return outer;
    }
    public static void main(String[] args) {
//        subset("","rithul");
        int[] arr={1,2,3};
        ArrayList<String> sub=new ArrayList<>();
        List<List<Integer>> subs=subsetInIteration(arr);
        System.out.println(subs);
    }
}
