package Recursion;
/*
1922. Count Good Numbers
A digit string is good if the digits (0-indexed) at even indices are even and 
the digits at odd indices are prime (2, 3, 5, or 7).
*/
public class GoodNumbers {
    static final long MOD = 1000000007;
    public int countGoodNumbers(long n) {

        long even = (n + 1) / 2;
        long odd = n / 2;

        long ans = (power(5, even) * power(4, odd)) % MOD;

        return (int) ans;
    }

    long power(long base, long exp) {

        if (exp == 0)
            return 1;

        long half = power(base, exp / 2);

        long result = (half * half) % MOD;

        if (exp % 2 == 1)
            result = (result * base) % MOD;

        return result;
    }
}
