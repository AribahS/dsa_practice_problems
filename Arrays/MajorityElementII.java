package Arrays;

import java.util.ArrayList;
import java.util.List;
/*
229. Majority Element II
Given an integer array of size n, find all elements that appear more than ⌊n / 3⌋ times.
*/
public class MajorityElementII {
    public List<Integer> majorityElement(int[] nums) {
       int cnt1=0;
       int cnt2=0;
       int n=nums.length;
       int cnd1=0;
       int cnd2=0;
       List<Integer> list=new ArrayList<>();
       for(int num: nums){
        if(cnd1==num){
           cnt1++;
        }
        else if(cnd2==num){
            cnt2++;
        }
        else if(cnt1==0){
            cnd1=num;
            cnt1=1;
        }
        else if(cnd2==0){
            cnd2=num;
            cnt2=1;
        }
        else{
            cnt1--;
            cnt2--;
        }
       } 
       cnt1=0;
       cnt2=0;
       for(int num: nums){
        if(num==cnd1){
            cnt1++;
        }
        else if(num==cnd2){
            cnt2++;
        }
       }
       if(cnt1>n/3){
        list.add(cnd1);
       }
       if(cnt2>n/3){
        list.add(cnd2);
       }
       return list;
    }
}
