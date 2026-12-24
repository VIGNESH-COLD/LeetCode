class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxsum = Integer.MIN_VALUE, minsum = Integer.MAX_VALUE;
        int max = 0, min = 0;
        for (int i : nums) {
            max += i;
            min += i;
            maxsum = Math.max(max, maxsum);
            minsum = Math.min(min, minsum);
            if (max < 0) {
                max = 0;
            }
            if (min > 0) {
                min = 0;
            }
        }
        return Math.max(maxsum, Math.abs(minsum));
    }
}