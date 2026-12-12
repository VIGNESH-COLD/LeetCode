class Solution {
    public static final int max = 1_0_0_0_0_0;
    public static final int min = -1_0_0_0_0_0;

    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];
            if (max1 < current) {
                max2 = max1;
                max1 = current;
            } else if (max2 < current) {
                max2 = current;
            }

            if (min1 > current) {
                min2 = min1;
                min1 = current;
            } else if (min2 > current) {
                min2 = current;
            }
        }
        long case1 = (long) max1 * max2 * max;
        long case2 = (long) min1 * max1 * min;
        long case3 = (long) min1 * max1 * max;
        long case4 = (long) min1 * min2 * max;
        return Math.max(case1, Math.max(case2, Math.max(case3, case4)));
    }
}