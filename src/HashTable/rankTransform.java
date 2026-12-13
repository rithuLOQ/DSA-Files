package HashTable;

import java.util.Arrays;
import java.util.Hashtable;

public class rankTransform {
    public static int[] arrayRankTransform(int[] arr) {
        if (arr == null) {
            return new int[0];
        }
        Hashtable<Integer, Integer> hashtable=new Hashtable<>();
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        int rank=1;
        for (int num : sorted){
            if (!hashtable.containsKey(num)){
                hashtable.put(num, rank);
                rank++;
            }
        }

        int[] result = new int[sorted.length];
        for (int i = 0; i < result.length; i++) {
            result[i] = hashtable.get(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr=arrayRankTransform(new int[]{37,12,28,9,100,56,80,5,12});
        System.out.println(Arrays.toString(arr));
    }
}
