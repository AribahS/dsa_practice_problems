package Basics;
/*
1838. Frequency of the Most Frequent Element
The frequency of an element is the number of times it occurs in an array.
You are given an integer array nums and an integer k. In one operation, you can choose an index of nums and increment the element at that index by 1.
Return the maximum possible frequency of an element after performing at most k operations.
*/
import java.util.Arrays;

public class MaxFrequency {
    public int maxFrequency(int[] nums, int k) {
      Arrays.sort(nums);
      int left=0;
      int maxFreq=0;
      long sum=0;
      for(int right=0;right<nums.length;right++){
        sum+=nums[right];
        while((long)nums[right]*(right-left+1)-sum>k){
          sum-=nums[left];
          left++;
        }
        maxFreq=Math.max(maxFreq, right-left+1);
      }
      return maxFreq;
    }
} 

