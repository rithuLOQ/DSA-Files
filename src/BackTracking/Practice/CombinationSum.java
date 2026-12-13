package BackTracking.Practice;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<Integer>(), candidates, target, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, ArrayList<Integer> tempList, int[] candidates, int remaining, int start) {
        if (remaining < 0){
            return;
        }
        else if (remaining == 0){
            result.add(new ArrayList<>(tempList));
        }
        else {
            for (int i = start; i < candidates.length; i++) {
                tempList.add(candidates[i]);
                backtrack(result, tempList, candidates, remaining - candidates[i], i);
                tempList.remove(candidates[i]);
            }
        }
    }
}
