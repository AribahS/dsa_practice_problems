package Recursion;
/*
Count all subsequences with sum K
Given an array nums and an integer k.Return the number of non-empty subsequences of nums such that the sum of all elements in the subsequence is equal to k.
Explanation : The possible subsets with sum k are [9, 1] , [4, 5, 1].
*/
public class CountSubsequence {
    public int countSubsequences(int[] nums, int index, int k) {
        if (index == nums.length) {
            if (k == 0) {
                return 1;
            }
            return 0;
        }
        int include = countSubsequences(nums, index + 1, k - nums[index]);
        int exclude = countSubsequences(nums, index + 1, k);
        return include + exclude;
    }

    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        return countSubsequences(nums, 0, k);
    }
}
