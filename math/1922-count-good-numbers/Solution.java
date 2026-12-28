class Solution {
    private static final long MOD = 1_000_000_007;

    public int countGoodNumbers(long n) {
        long even = (n + 1) / 2;
        long odd = n / 2;

        long ans = power(5, even) * power(4, odd) % MOD;
        return (int) ans;
    }

    private long power(long x, long p) {
        long ans = 1;
        while (p > 0) {
            if (p % 2 == 1) {
                ans = ans * x % MOD;
            }
            x = x * x % MOD;
            p = p / 2;
        }
        return ans;
    }
}
