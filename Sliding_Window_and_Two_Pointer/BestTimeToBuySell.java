package Sliding_Window_and_Two_Pointer;
/*
121. Best Time to Buy and Sell Stock
You are given an array prices where prices[i] is the price of a given stock on the ith day.
You want to maximize your profit by choosing a single day to buy one stock and 
choosing a different day in the future to sell that stock.
Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
*/
public class BestTimeToBuySell {
    public int maxProfit(int[] prices) {
        int l=0;
        int r=1;
        int n=prices.length;
        int maxP=0;
        while(r<n){
            if(prices[l]<prices[r]){
                int profit=prices[r]-prices[l];
                maxP=Math.max(maxP,profit);
            }else{
                l=r;
            }
            r++;
        }
        return maxP;
    }
}
