package Leetcode;

import java.util.Arrays;

//https://leetcode.com/problems/minimum-number-of-operations-to-move-all-balls-to-each-box/?envType=problem-list-v2&envId=array
public class movingBalls {
    public static int[] minOperations(String boxes) {
        int[] newArr=new int[boxes.length()];
        for (int i=0;i<boxes.length();i++){
            int count=0;
            for (int j = 0; j < boxes.length(); j++) {
                if (boxes.charAt(j)=='1'){
                    count+=Math.abs(i-j);
                }
            }
            newArr[i]=count;
        }
        return newArr;
    }

    public static void main(String[] args) {
        String boxes="001011";
        System.out.println(Arrays.toString(minOperations(boxes)));
    }
}
