package Leetcode;

import java.util.ArrayList;
import java.util.Arrays;
//https://leetcode.com/problems/reverse-words-in-a-string/submissions/2063522806/
public class reverseSentances {
    public static String reverseWords(String s) {
        if (s.equals("")){
            return s;
        }
        int start=0;
        int end=0;
        for (int i=0;i<s.length();i++){
            if (s.charAt(i)!=' '){
                start=i;
                break;
            }
        }
        for (int i = s.length()-1; i >= 0; i--) {
            if (s.charAt(i)!=' '){
                end=i;
                break;
            }
        }
        String trimmed=s.substring(start,end+1);
        if (trimmed.isEmpty()) return "";
        String[] list = trimmed.split("\\s+");
        StringBuilder string=new StringBuilder();
        for (int i = list.length-1; i >= 0 ; i--) {
            if (i==0){
                string.append(list[i]);
            }
            else {
                string.append(list[i]+" ");
            }

        }
      return (string.toString());
    }


     public static String reverseWordsMethod2(String s){
        s=s.trim();
        if (s.isEmpty()) return "";
        char[] arr=s.toCharArray();
        swap(arr, 0, arr.length-1);
        int i=0;
        while (i < arr.length){
            if (arr[i]==' '){
                i++;
                continue;
            }
            int j=i;
            while (j<arr.length && arr[j]!=' '){
                j++;
            }
            swap(arr,i, j-1);
            i=j;
        }
        StringBuilder result=new StringBuilder();
        int index=0;
         while(index<arr.length) {
             if (arr[index]!=' '){
                 result.append(arr[index]);
                 index++;
             }
             else if (index < arr.length-1 && arr[index]==' ' && arr[index+1]!=' '){
                 result.append(arr[index]);
                 index++;
             }
             else {
                 int temp=index;
                 while ( temp<arr.length && arr[temp]==' '){
                     temp++;
                 }
                 if (temp<arr.length){
                     result.append(arr[index]);
                 }
                 index=temp;
             }
         }
        return result.toString();
     }
     private static void swap(char[] arr, int start, int end){
            while (start<end){
                char temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
     }


    public static void main(String args[]){
        System.out.println(reverseWords("the sky is blue"));

        System.out.println(reverseWordsMethod2("the   sky is blue"));
    }
}
