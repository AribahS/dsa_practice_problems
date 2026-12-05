package Recursion;
/*
78. Subsets
Given an integer array nums of unique elements, return all possible subsets (the power set).
The solution set must not contain duplicate subsets. Return the solution in any order.
*/
import java.util.ArrayList;
import java.util.List;

public class Subsets {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> result=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<(1<<n); i++){
            List<Integer> subset=new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))>0){
                    subset.add(nums[j]);
                }
            }
            result.add(subset);
        }
        return result;
    }
}
