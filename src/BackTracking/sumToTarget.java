package BackTracking;

import java.util.ArrayList;
import java.util.List;
//https://leetcode.com/problems/combination-sum/submissions/2001140416/?envType=problem-list-v2&envId=backtracking
public class sumToTarget {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result=new ArrayList<>();
        backtrack(result,new ArrayList<>(),candidates,target,0);
        return result;
    }
    //Result list stores the all the list of values which can be added to get target
    //Templist is to store the values of every sublist which is stored in main list
    //Remain is the keyword that represents the number which is remaining that need to be summed in order to get the target value
    private static void backtrack(List<List<Integer>> result,List<Integer> tempList, int[] candidates, int remain,int start){
        //If remain is less than 0 then skip
        if(remain<0){
            return;
        }
        //If remain is 0 then we have achieved the target so add the list in result main list
        else if(remain==0){
            result.add(new ArrayList<>(tempList));
        }
        //Main program starts
        else {
            //the loop runs from start value and till the length of the candidate to access all the values in the candidate array
            for (int i = start; i < candidates.length; i++) {
                //Were including the candidate of ith index number in belief that it could lead to target
                tempList.add(candidates[i]);
                //recursion happens here. remain value is remaining - added number which is candidate of i
                //the start is from
                backtrack(result,tempList,candidates,remain-candidates[i],i);
                //here backtrack happens. Removing the added value in tempList.add(candidates[i]);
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