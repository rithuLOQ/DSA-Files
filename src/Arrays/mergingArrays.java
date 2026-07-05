package Arrays;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class mergingArrays {
    public int[][] merge(int[][] intervals) {
        if(intervals.length<=1){
            return intervals;
        }
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]> finalArr=new ArrayList<>();
        int[] current=intervals[0];
        finalArr.add(current);
        for (int i = 1; i < intervals.length; i++) {
            int[] nextArray=intervals[i];
            int currentLast=current[1];
            int nextFirst=nextArray[0];
            int nextEnd=nextArray[1];
            if (currentLast>=nextFirst){
                current[1]=Math.max(currentLast,nextEnd);
            }
            else {
                current=nextArray;
                finalArr.add(current);
            }
        }
        return finalArr.toArray(new int[finalArr.size()][]);

    }
}
