package Basics;
/*
Count number of odd digits in a number
You are given an integer n. You need to return the number of odd digits present in the number.
The number will have no leading zeroes, except when the number is 0 itself.
*/
public class CountOddDigits {
    public int countOddDigit(int n) {
        int count = 0;

        while (n > 0) {
            int r = n % 10;
            n = n / 10;

            if (r % 2 != 0) {
                count++;
            }
        }

        return count;
    }
}
