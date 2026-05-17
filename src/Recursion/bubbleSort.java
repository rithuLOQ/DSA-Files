package Recursion;
import java.util.Arrays;
public class bubbleSort {
    //This approach is done using the triangle method
    //***
    //**
    //*
    //here the c is incremented when every comparision is done and
    //r is increment after every large element is placed in the last index
    static void sort(int arr[],int r,int c){
        if (r==0){
            return;
        }
        if (r>c){
            //Helps to find the largest number in every iteration and swaps it continuously until it reaches the  last index
            if (arr[c]>arr[c+1]){
                int temp=arr[c];
                arr[c]=arr[c+1];
                arr[c+1]=temp;
            }
            sort(arr,r,c+1);
        }
        //Once the largest element of each iteration is reached the last index of the iteration range
        //the program resets the iteration to 0 and reduces the size of the array to -1 because as we know the last index contains the
        //largest element in ascending order
        else{
            sort(arr,r-1,0);
        }
    }

    public static void main(String[] args) {
        int[] arr={4,6,3,2,1};
        sort(arr,arr.length-1,0);
        System.out.println(Arrays.toString(arr));
    }
}
