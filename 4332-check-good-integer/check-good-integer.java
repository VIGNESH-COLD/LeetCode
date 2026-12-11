class Solution {
    public boolean solve(int n) {
        int sum = 0;
        int square = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            square += digit * digit;
            n /= 10;
        }
        return Math.abs(sum - square) >= 50;
    }

    public boolean checkGoodInteger(int n) {
        return solve(n);
    }
}