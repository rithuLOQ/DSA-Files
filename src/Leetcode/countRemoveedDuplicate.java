package Leetcode;

import java.util.Arrays;
//https://leetcode.com/problems/remove-duplicates-from-sorted-array/description/?envType=problem-list-v2&envId=array
public class countRemoveedDuplicate {
    public static int removeDuplicates(int[] nums) {
        // 💡 Edge case handling: If the array is empty, there are 0 unique elements
        if (nums.length == 0) return 0;

        // 1️⃣ Create a temporary array of the same size to store unique elements
        int[] newArr = new int[nums.length];

        // 2️⃣ 'index' tracks where to insert the next unique element in newArr
        // It also naturally counts the total number of unique elements found!
        int index = 0;

        // 3️⃣ 'value' keeps track of the last unique number we've seen and processed
        int value = nums[0];

        // 4️⃣ The first element is always unique, so place it at the start of newArr
        newArr[index] = value;
        index++; // Move the pointer to the next empty slot in newArr

        // 5️⃣ Loop through the rest of the original array starting from index 1
        for (int i = 1; i < nums.length; i++) {

            // If the current number is DIFFERENT from the last unique 'value' we stored...
            if (value != nums[i]) {
                newArr[index] = nums[i];  // ...copy it over to our unique array
                index++;                  // ...move our unique array pointer forward
                value = nums[i];          // ...update 'value' to be this new unique number
            }
            // 🔄 Note: If value == nums[i], it's a duplicate!
            // The loop just skips it and moves to the next element.
        }

        // 6️⃣ Copy all elements from the temporary 'newArr' back into the original 'nums' array
        // This satisfies the "in-place" requirement by modifying the original reference.
        for (int i = 0; i < nums.length; i++) {
            nums[i] = newArr[i];
        }

        // 7️⃣ Return 'index', which equals the total count of unique elements (our 'k')
        return index;
    }

    public static void main(String[] args) {
        int[] arr={0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates(arr));
    }
}
