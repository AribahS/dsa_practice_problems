package Arrays;
/*
485. Max Consecutive Ones
Given a binary array nums, return the maximum number of consecutive 1's in the array.
*/
public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n= nums.length;
        int count=0;
        int max=0;
        for(int i=1;i<n;i++){
           if(nums[i]==1){
                count++;
            }
            else{
                count=0;
            }
           max= Math.max(max, count);
        }
        return max;
    }
}