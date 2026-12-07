package Recursion;

import java.util.ArrayList;
import java.util.List;
/*
39. Combination Sum
Given an array of distinct integers candidates and a target integer target, 
return a list of all unique combinations of candidates where the chosen numbers sum to target. 
You may return the combinations in any order.
The same number may be chosen from candidates an unlimited number of times. 
Two combinations are unique if the frequency of at least one of the chosen numbers is different.
*/
public class CombinationSum {
    private void backtrack(int index, int target, int[] candidates, List<Integer> current, List<List<Integer>> answer){
        if(target==0){
            answer.add(new ArrayList<>(current));
            return;
        }
        if(index==candidates.length){
            return;
        }
        if(candidates[index]<=target){
            current.add(candidates[index]);
            backtrack(index, target-candidates[index], candidates, current, answer);
            current.remove(current.size()-1);
        }
        else{

        }
        backtrack(index+1, target, candidates, current, answer);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answer= new ArrayList<>();
        List<Integer> current= new ArrayList<>();
        backtrack(0, target, candidates, current, answer);
        return answer;
    }
}
