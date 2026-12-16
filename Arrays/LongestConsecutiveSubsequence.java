package Arrays;
/*
128. Longest Consecutive Sequence
Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
You must write an algorithm that runs in O(n) time.
*/
import java.util.HashSet;
public class LongestConsecutiveSubsequence {
   public int longestConsecutive(int[] nums){
        int n=nums.length;
        if(n==0){
            return 0;
        }
        int longest=1;
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                int cnt=1;
                int x=num;
                while(set.contains(x+1)){
                    cnt++;
                    x++;
                }
                longest=Math.max(longest,cnt);
            }
        }
        return longest;
   } 
}
