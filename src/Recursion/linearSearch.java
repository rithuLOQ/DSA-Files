package Recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class linearSearch {
    //Checks if the value is present in the array
    static boolean search(int[] arr, int target,int index){
        if (arr.length-1<index){
            return false;
        }
        return arr[index]==target || search(arr,target,index+1);
    }
    // Finds the index of the target value
    static int findIndex(int[] arr, int target, int index){
        if (arr.length-1<index){
            return -1;
        }
        if (arr[index]==target){
            return index;
        }
        return findIndex(arr,target,index+1);

    }
    //Searches the array from the last index
    static int findIndexLast(int[] arr, int target, int index){
        if (index<0){
            return -1;
        }
        if (arr[index]==target){
            return index;
        }
        return findIndexLast(arr,target,index-1);
    }
    //Returns the all index of the element
    static ArrayList<Integer> index=new ArrayList<>();
    static void findAllIndexes(int[] arr, int target,int indexes){
        if (arr.length-1<indexes){
            return;
        }
        if (arr[indexes]==target){
            index.add(indexes);
        }
        findAllIndexes(arr,target,indexes+1);
    }
    //returns the indexes of the target present in different indexes in the array
    static ArrayList findAllIndexes1(int[] arr,int target,int indexes,ArrayList list){
        if (arr.length-1<indexes){
            return list;
        }
        if (arr[indexes]==target){
            list.add(indexes);
        }
        return findAllIndexes1(arr,target,indexes+1,list);
    }
    //This approach is inefficient because were creating a new object in every recursive call but still implementing this to get an idea
    //We dont take list as an argument in this method
    static ArrayList<Integer> findAllIndexes2(int[] arr, int target, int index){
        ArrayList<Integer> list=new ArrayList<>();
        if (arr.length-1<index){
            return list;
        }
        if (arr[index]==target){
            list.add(index);
        }
        // This syntax is ran when the recursion returns back to the up recursive function
        // What it does is, it adds the index that this recursive function found with the list that is given by the down recursive function
        // Then it returns the total list to upper recursive function
        ArrayList<Integer> ansBeforeReturn=findAllIndexes2(arr,target,index+1);
        list.addAll(ansBeforeReturn);
        return list;
    }
    public static void main(String[] args) {
        int[] arr={1,5,4,6,3};
        //Has or not
        System.out.println(search(arr,3,0));
        //Finding index from first
        System.out.println(findIndex(arr,3,0));
        //Finding index from last
        System.out.println(findIndexLast(arr,30,arr.length-1));
        //Using the arraylist outside the function
        int[] arr2={1,2,3,4,4,5,6,7,4};
        findAllIndexes(arr2,4,0);
        System.out.println(index);
        //Using the function that contains the list in the parameters
        int[] arr1={1,2,3,4,4,5,6,7,4};
        ArrayList list=new ArrayList<>();
        findAllIndexes1(arr1,4,0,list);
        System.out.println(index);
        //Without argument
        System.out.println(findAllIndexes2(arr1,4,0));
    }
}
