package Recursion;
/*
40. Combination Sum II
Given a collection of candidate numbers (candidates) and a target number (target), 
find all unique combinations in candidates where the candidate numbers sum to target.
Each number in candidates may only be used once in the combination.
*/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumII {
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
            backtrack(index+1, target-candidates[index], candidates, current, answer);
            current.remove(current.size()-1);
        }
        int next=index+1;
        while(next<candidates.length && candidates[next]==candidates[index]){
            next++;
        }
        backtrack(next, target, candidates, current, answer);
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> answer= new ArrayList<>();
        List<Integer> current= new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0, target, candidates, current, answer);
        return answer;
    }
}
