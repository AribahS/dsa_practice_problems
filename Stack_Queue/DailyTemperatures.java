package Stack_Queue;
/*
739. Daily Temperatures
Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i]
is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for 
which this is possible, keep answer[i] == 0 instead.
*/
import java.util.Stack;

public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temperatures) {
       int n=temperatures.length;
       int[] res=new int[n];
       Stack<int[]> stack=new Stack<>();
       for(int i=0;i<n;i++){
        int t=temperatures[i];
        while(!stack.isEmpty() && t>stack.peek()[0]){
            int[] pair=stack.pop();
            res[pair[1]]=i-pair[1];
        }
        stack.push(new int[]{t, i});
       } 
       return res;
    }
}
