package BackTracking;
import java.util.*;
public class combination {
        public static List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> result=new ArrayList<>();
            backtrack(result,new ArrayList<>(),candidates,target,0);
            return result;
        }
        private static void backtrack(List<List<Integer>> result,List<Integer> tempList, int[] candidates, int remain,int start){
            if(remain<0){
                return;
            }
            else if(remain==0){
                result.add(new ArrayList<>(tempList));
            }
            else {
                for (int i = start; i < candidates.length; i++) {
                    tempList.add(candidates[i]);
                    backtrack(result,tempList,candidates,remain-candidates[i],i);
                    tempList.remove(tempList.size()-1);
                }
            }
        }

    public static void main(String[] args) {
            int[] candidates={10,1,2,7,6,1,5};
            int target=8;
        System.out.println(combinationSum(candidates,target));
    }
}