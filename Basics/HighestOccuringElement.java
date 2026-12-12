package Basics;
/*
Highest Occurring Element in an Array
Given an array nums of n integers, find the most frequent element in it 
i.e., the element that occurs the maximum number of times. 
If there are multiple elements that appear a maximum number of times, find the smallest of them.
*/
import java.util.HashMap;

public class HighestOccuringElement {

    public int mostFrequentElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int maxFrequency = 0;
        int answer = Integer.MAX_VALUE;
        for (int num : map.keySet()) {
            int frequency = map.get(num);
            if (frequency > maxFrequency) {
                maxFrequency = frequency;
                answer = num;
            }
            else if (frequency == maxFrequency && num < answer) {
                answer = num;
            }
        }
        return answer;
    }
}
