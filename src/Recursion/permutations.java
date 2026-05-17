package Recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//https://leetcode.com/problems/permutations/description/
public class permutations {
    public static void perm(String processed, String unprocessed){
        if(unprocessed.isEmpty()){
            System.out.println(processed);
            return;
        }
        char ch=unprocessed.charAt(0);
        for (int i=0;i<=processed.length();i++){
            String f= processed.substring(0,i);
            String s= processed.substring(i,processed.length());
            perm(f+ch+s , unprocessed.substring(1));
        }
    }
//Using ArrayList<String>
public static ArrayList<String> permArray(String processed, String unprocessed, ArrayList<String> allEl){
    if(unprocessed.isEmpty()){
        allEl.add(processed);
        return allEl;
    }
    char ch=unprocessed.charAt(0);
    for (int i=0;i<=processed.length();i++){
        String f= processed.substring(0,i);
        String s= processed.substring(i,processed.length());
        permArray(f+ch+s , unprocessed.substring(1),allEl);
    }
    return allEl;
}
    //Using ArrayList<String> but not in arguments PG 64
    public static ArrayList<String> permArrayNoArgument(String processed, String unprocessed){
        //My approach which is to minimize the array creation for last index
//        ArrayList<String> ans=new ArrayList<>();
//        if(unprocessed.isEmpty()){
//            //Creating a new arrayList since the return type is arrayList and the ans arrayList is created after this line
//            //ArrayList<String> allEl=new ArrayList<>();
//            ans.add(processed);
//            return ans;
//        }

        if(unprocessed.isEmpty()){
            //Creating a new arrayList since the return type is arrayList and the ans arrayList is created after this line
            ArrayList<String> allEl=new ArrayList<>();
            allEl.add(processed);
            return allEl;
        }
        ArrayList<String> ans=new ArrayList<>();
        char ch=unprocessed.charAt(0);
        for (int i=0;i<=processed.length();i++){
            String f= processed.substring(0,i);
            String s= processed.substring(i,processed.length());
            //Adding all the returned value from the recursive call to the ans array and the ans array is returned in
            // every recursive call and adds all the elements received in final array
            ans.addAll(permArrayNoArgument(f+ch+s , unprocessed.substring(1)));
        }
        return ans;
    }

    public static void main(String[] args) {
        ArrayList<String> processing=new ArrayList<>();
        ArrayList<String> ans=permArrayNoArgument("","abc");
        System.out.println(ans);
    }
}
