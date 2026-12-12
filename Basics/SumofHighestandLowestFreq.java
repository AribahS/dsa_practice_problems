package Basics;
/*
Sum of Highest and Lowest Frequency
Given an array of n integers, find the sum of the frequencies of the 
highest occurring number and lowest occurring number.
*/

import java.util.HashMap;
public class SumofHighestandLowestFreq {
    public int sumHighestAndLowestFrequency(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int max = 0;
        int min = Integer.MAX_VALUE;
        for (int frequency : map.values()) {
            if (frequency > max) {
                max = frequency;
            }
            if (frequency < min) {
                min = frequency;
            }
        }
        return max + min;
    }
}

