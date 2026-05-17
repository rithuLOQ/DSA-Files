package Leetcode.BinarySearch;
//https://leetcode.com/problems/find-smallest-letter-greater-than-target/submissions/1934951268/
public class floorString {
    public static char nextGreatestLetter(char[] letters, char target) {
        if (target<letters[0] || target>letters[letters.length-1]){
            return letters[0];
        }
        int start=0;
        int end=letters.length-1;
        while (start<=end){
            int mid=start+(end-start)/2;
            if (letters[mid]>target){
                end=mid-1;
            }
            else if (letters[mid]<=target){
                start=mid+1;
            }
        }
        return letters[start%letters.length];

    }

    public static void main(String[] args) {
        char[] letters={'c','f','j'};
        char target='j';
        System.out.println(nextGreatestLetter(letters,target));
    }
}
