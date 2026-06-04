package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/reverse-string/submissions/2010555263/?envType=problem-list-v2&envId=d515v6rd
public class reversingString {
    public static void reverseString(char[] s) {
        int n=s.length/2;
        for (int i=0;i<n;i++){
            swap(s, i,s.length-i-1);
        }
    }
    public static void swap(char[] arr,int a,int b){
        char temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }

    public static void main(String[] args) {
        char[] s={'H','a','n','n','a','h'};
        reverseString(s);
        System.out.println(Arrays.toString(s));
    }
}
