package Arrays;
/*
53. Maximum Subarray
Given an integer array nums, find the subarray with the largest sum, and return its sum.
*/
public class MaximumSubarraySum {
    public int maxSubArray(int[] nums) {
        int n= nums.length;
        int curr=nums[0];
        int maxSum=nums[0];
        for(int i=0;i<n;i++){
            curr=Math.max(nums[i], curr+nums[i]);
            maxSum=Math.max(maxSum,curr);
        }
        return maxSum;
    }
}
