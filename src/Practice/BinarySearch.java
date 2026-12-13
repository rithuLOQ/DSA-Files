package Practice;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
//        System.out.print("Enter the size of the array: ");
//         int i = scan.nextInt();
//        System.out.println();
        int[] arr = {1,2,3,4,5};
//        System.out.print("Enter the elements: ");
//        for (int j = 0; j < i; j++) {
//            arr[j] = scan.nextInt();
//        }
        System.out.println();
        System.out.print("Enter the number to search: ");
        int find = scan.nextInt();
        System.out.println();
        System.out.print("Index of the element: ");
        int mid = 0;
        int left = 0;
        int right = arr.length - 1;
        while (left < right){
            mid = (right + left) / 2;
            if (arr[mid] < find){
                left = mid + 1;
            } else if (arr[mid] > find) {
                right = mid - 1;
            }
            else {
                System.out.println(mid);
                break;
            }
        }
        System.out.println(mid);
    }
}
