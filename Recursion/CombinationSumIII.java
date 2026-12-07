package Recursion;

import java.util.ArrayList;
import java.util.List;
/*
216. Combination Sum III
Find all valid combinations of k numbers that sum up to n such that the following conditions are true:
Only numbers 1 through 9 are used.
Each number is used at most once.
Return a list of all possible valid combinations. 
The list must not contain the same combination twice, and the combinations may be returned in any order.
*/
public class CombinationSumIII {
    private void backtrack(int start, int k, int target, List<Integer> current, List<List<Integer>> ans){
        if(current.size()==k && target==0){
            ans.add(new ArrayList<>(current));
            return;
        }
        if(current.size()>=k || target<=0){
            return;
        }
        for(int i=start; i<=9; i++){
            current.add(i);
            backtrack(i+1, k, target-i, current, ans);
            current.remove(current.size()-1);
        }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(1, k, n, current, ans);

        return ans;
    }
}
