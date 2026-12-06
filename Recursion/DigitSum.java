package Recursion;
/*
Sum of Digits in a Given Number
Given an integer num, repeatedly add all its digits until the result has only one digit, and return it.
*/
public class DigitSum {
    public int digitSum(int num) {
        if (num == 0) {
            return 0;
        }
        return (num % 10) + digitSum(num / 10);
    }

    public int sumOfDigits(int num) {
        if (num < 10) {
            return num;
        }
        int sum = digitSum(num);
        return sumOfDigits(sum);
    }
} 
