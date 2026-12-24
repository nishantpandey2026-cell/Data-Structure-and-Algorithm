class Solution {
    public int arrangeCoins(int n) {

        long i = 1;
        long j = n;

        while (i <= j) {

            long mid = i + (j - i) / 2;

            long coins = mid * (mid + 1) / 2;

            if (coins == n) {
                return (int) mid;
            }
            else if (coins > n) {
                j = mid - 1;
            }
            else {
                i = mid + 1;
            }
        }

        return (int) j;
    }
}