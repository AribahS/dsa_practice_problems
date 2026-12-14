package Arrays;
/*169. Majority Element
Given an array nums of size n, return the majority element.
The majority element is the element that appears more than ⌊n / 2⌋ times. 
You may assume that the majority element always exists in the array.
*/
public class MajorityElementI {
    public int majorityElement(int[] nums) {
        int cnt=0;
        int candidate=-1;
        int n=nums.length;
        for(int num:nums){
            if(cnt==0){
            candidate=num;
            }
             if(num==candidate){
                cnt++;
            }
            else{
                cnt--;
            }
        }
        return candidate;
    }
} 

