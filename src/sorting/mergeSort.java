package sorting;
//Page 58,59L
import java.util.Arrays;
public class mergeSort {
    static int[] doMergeSort(int[] arr){
        if (arr.length==1){
            return arr;
        }
        int mid= arr.length/2;
        //this helps to divide the array into half and do merge sort for those divided array.
        //Arrays.copyOfRange(Array that needs to be copied as a new object, starting index, ending index(ending index should be mentioned as end+1, then only it considers till end))
        int[] left= doMergeSort(Arrays.copyOfRange(arr,0,mid));
        int[] right=doMergeSort(Arrays.copyOfRange(arr,mid,arr.length));
        //after getting two sorted arrays left and right. we have to merge those.
        return merge(left,right);
    }
    static int[] merge(int[] first,int[] second){
        //Create an array to mix both first and second array
        int[] mix=new int[first.length+ second.length];
        //f is the pointer that points the index of first array
        int f=0;
        //s is the pointer that points the index of the second array
        int s=0;
        //index of the mix ie the new array
        int index=0;
        //This while loop compares the index of the first and second one
        while (f<first.length&&s< second.length){
            //if the first index is smaller than the second then the first ones value is stored first and incremented the index of first by one
            if (first[f]<second[s]){
                mix[index]=first[f];
                f++;
            }
            //else if second is greater then same is done with second
            else {
                mix[index]=second[s];
                s++;
            }
            //don't forget to increase the index of mix or every changes happens in same index
            index++;
        }
        //if the first array is greater than the second array then the extra elements in the first array is added to the end of the mix without comparing because anyways the
        //array is sorted and second array size is smaller indicates that the elements in the second array's value is lesser than the extra value in the first one
        while(f<first.length){
            mix[index]=first[f];
            f++;
            index++;
        }
        //same for second array
        while(s<second.length){
            mix[index]=second[s];
            s++;
            index++;
        }
        //return the mixed array
        return mix;
    }
    //merge is done using the same array. that is no array is created inside
    //The return type is void because it doesn't gives us New array but just sorts the original array itself
    static void mergeSortArray(int[] arr, int s, int e){
        if (e - s == 1) {
            return;
        }
        int mid=(s+e)/2;
        //Here were not creating Separate arrays To store First half and second half of the array
        //Since we are modifying the array we are directly calling the recursive function
        mergeSortArray(arr,s,mid);
        mergeSortArray(arr,mid,e);
        //Merging the array
        mergeInArray(arr,s,mid,e);
    }

    static void mergeInArray(int[] arr,int s,int m, int e){
        //Here there is no other choice we should create a new array
        int[] mix=new int[e-s];
        //This points to the Starting position of the array
        int i=0;
        //This points to the middle of the array
        //because there is where the second half of the array starts
        int j=m;
        //This denotes the Index of Mix arr
        int k=0;
        //Initialising the The gap between Starting index of first Part of array and second part of array is equal
        while (i<m && j<e){
            //This if statement denotes that if the Value of First part of array which is i is smaller than the value of second part of array which M denotes
            // Then just Add the smaller number Which is in First part of the array to the mix array
            if (arr[i]<arr[j]){
                mix[k]=arr[i];
                i++;
            }
            //The vice versa of the if statement
            else {
                mix[k]=arr[j];
                j++;
            }
            k++;
        }
        //If the first part of array Is larger than the second part of the array
        // Then the programme Add the those remaining values which are present in extra indexes of array to the mix
        //arr[1 to mid]={4,5,7,8}
        //arr[mid to end]={1,2,6}
        //In this loop The eight will be added to the mix In order to Give the full array
        // The 8 is not Compared with the Second part of array because
        // Anyways the second part of array is already sorted and the maximum value of second array will be Compared with the First part of the array
        while (i<m){
            mix[k]=arr[i];
            i++;
        }
        while (j<e){
            mix[k]=arr[j];;
            j++;
        }
        //Making the mix=array because mix is the array which merged the original array
        for (int l=0;l< mix.length;l++){
            arr[s+k]=mix[k];
        }
    }

    public static void main(String[] args) {
        int[] arr={3,4,5,2,1};
        System.out.println(Arrays.toString(doMergeSort(arr)));
        int[] arr1={3,4,5,2,1};
        mergeSortArray(arr1,0,arr1.length);
        System.out.println(Arrays.toString(arr));

    }
}
