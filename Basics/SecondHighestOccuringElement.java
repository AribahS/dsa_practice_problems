package Basics;
/*
Second Highest Occurring Element
Given an array of n integers, find the second most frequent element in it.
If there are multiple elements that appear second most frequent times, find the smallest of them.
If second most frequent element does not exist return -1
*/
import java.util.HashMap;

public class SecondHighestOccuringElement {
    public int secondMostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int maxFrequency = 0;
        int secondFrequency = 0;
        for (int frequency : map.values()) {
            if (frequency > maxFrequency) {
                secondFrequency = maxFrequency;
                maxFrequency = frequency;
            }
            else if (frequency < maxFrequency &&
                     frequency > secondFrequency) {
                secondFrequency = frequency;
            }
        }
        if (secondFrequency == 0) {
            return -1;
        }
        int ans = Integer.MAX_VALUE;
        for (int num : map.keySet()) {

            if (map.get(num) == secondFrequency && num < ans) {
                ans = num;
            }
        }

        return ans;
    }
}


