package Arrays;
/*
Test Result
1. Two Sum
You are given an array of integers nums and an integer target, 
return indices of the two numbers such that they add up to target.
*/
import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int diff=target-nums[i];
            if(map.containsKey(diff)){
                return new int[] {map.get(diff),i};
            }
            map.put(num,i);
        }
        return new int[] {};
    }

}
