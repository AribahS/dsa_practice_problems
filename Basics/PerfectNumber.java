package Basics;
/*
507. Perfect Number
A perfect number is a positive integer that is equal to the sum of its positive divisors, 
excluding the number itself. A divisor of an integer x is an integer that can divide x evenly.
Given an integer n, return true if n is a perfect number, otherwise return false.
*/
public class PerfectNumber {
    public boolean checkPerfectNumber(int num) {
        if(num==1){
            return false;
        }
        int sum=0;
        int limit=num/2;
        for(int i=1;i<=limit;i++){
            if(num%i==0){
                sum+=i;
            }
        }
        if(sum==num) return true;
        else return false;
    }
}
