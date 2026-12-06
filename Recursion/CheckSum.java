package Recursion;
/*
Check if there exists a subsequence with sum K
Given an array nums and an integer k. 
Return true if there exist subsequences such that the sum of all elements in subsequences is equal to k else false.
*/
public class CheckSum {
    public boolean checkSum(int[] nums, int index, int k){
        if(k==0){
            return true;
        }
        if(index==nums.length){
            return false;
        }
        boolean include = checkSum(nums, index+1, k-nums[index]);
        boolean exclude = checkSum(nums, index+1, k);
        return include || exclude;
    }
    public boolean checkSumSubsequence(int[] nums, int k){
        return checkSum(nums, 0, k);
    }
}
