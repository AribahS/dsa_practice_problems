package Sliding_Window_and_Two_Pointer;
/*
11. Container With Most Water
You are given an integer array height of length n. There are n vertical lines drawn such that 
the two endpoints of the ith line are (i, 0) and (i, height[i]).
Find two lines that together with the x-axis form a container, such that the container contains the most water.
Return the maximum amount of water a container can store.
Notice that you may not slant the container.
*/
public class ContainerWithMostWater {
    public int maxArea(int[] height) {
       int res=0;
       int n=height.length;
       int l=0;
       int r=n-1;
       while(l<r){
        int area=Math.min(height[l],height[r])*(r-l);
        res=Math.max(res, area);
        if(height[l]<=height[r]){
            l++;
        }
        else{
            r--;
        }
       }
       return res; 
    }
}

