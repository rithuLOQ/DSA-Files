package sorting;

import java.util.Arrays;
//Page Number 59 and 60
public class quickSort {
    //The low and Variables help Tell us In which part of the array we are in
    static void doQuickSort(int[] arr, int low, int high){
        //This is break statement the programme breaks further recursion
        // when the low>=high
        if (low>=high){
            return;
        }
        //Start and end helps in swapping the elements inside the Array
        //In detail they start and end are the one which access the every index of the array
        int start=low;
        int end=high;
        int pivot=start+(end-start)/2;
        while (start<=end){
            //if Start element of array is less than the pivot element of the array then already that element is in Correct position so increment the start
            while(arr[start]<arr[pivot]){
                start++;
            }
            //if end element of array is greater than the pivot element of the array then already that element is in Correct position so decrement the end
            while (arr[end]>arr[pivot]){
                end--;
            }
            //We are again checking if start is lesser than end because the main while loop checks at initial stage but
            //afterwards the sub while loops will definitely would have changed the value of Start and end
            //There is also a chance that The value of start would have crossed the end. But the while look checks only after completing this and goes to Next iteration
            //This if statement is access to only The while loop above this if statement is false
            // Which means the value of Start is Greater than pivot and value of end is less than the pivot
            if(start<=end){
                //This if statement swaps Value of start and end in the array
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;
            }
        }
        //As you can see in the notes the start value will goes next to the pivot element and end value will come before to the pivot Element
        //which helps to split the array into to half
        //low denotes the first index of the array and high denotes the end index of the array
        //eventually after placing the pivot element in its position, the start will be pivot+1 and end becomes pivot-1 and breaks the main while loop
        //which helps to access the 2 arrays which is LHS and RHS of pivot. LHS=arr[0,pivot-1] and RHS=[pivot+1, end of the array]
        doQuickSort(arr,low,end);
        doQuickSort(arr, start,high);
    }

    public static void main(String[] args) {
        int[] arr={5,4,3,2,1};
        doQuickSort(arr,0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
