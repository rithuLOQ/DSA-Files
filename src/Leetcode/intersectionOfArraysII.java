package Leetcode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
//https://leetcode.com/problems/intersection-of-two-arrays-ii/
public class intersectionOfArraysII {
    public static int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> count1 = new HashMap<>();
        HashMap<Integer, Integer> count2 = new HashMap<>();
        for (int i = 0; i < nums1.length; i++) {
            count1.put(nums1[i], count1.getOrDefault(nums1[i], 0)+1);
        }
        for (int i = 0; i < nums2.length; i++) {
            count2.put(nums2[i], count2.getOrDefault(nums2[i], 0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>();
        Set<Integer> set = count1.keySet();
        for(int key : set){
            if (count2.containsKey(key)){
                int min = Math.min(count1.get(key), count2.get(key));
                for (int i = 0; i < min; i++) {
                    list.add(key);
                }
            }
        }
        int[] result = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        
    }
}
