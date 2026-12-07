package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/*
90. Subsets II
Given an integer array nums that may contain duplicates, return all possible subsets (the power set).
The solution set must not contain duplicate subsets. Return the solution in any order.
*/
public class SubsetsII {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
       Set<List<Integer>> set=new HashSet<>();
       List<List<Integer>> result=new ArrayList<>();
       Arrays.sort(nums);
        int n=nums.length;
        for(int i=0;i<(1<<n); i++){
            List<Integer> subset=new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))>0){
                    subset.add(nums[j]);
                }
            }
            set.add(subset);
        }
        return new ArrayList<>(set);
    }   
    }
