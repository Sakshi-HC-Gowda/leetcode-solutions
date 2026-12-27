class Solution {
    public long countCommas(long n) {
        long ans = 0;
        long threshold = 1000L; // 10^3

        while (threshold <= n) {
            ans += (n - threshold + 1);
            threshold *= 1000L;
        }

        return ans;
    }
}