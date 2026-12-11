class Solution {
    public int minimumDifference(int[] nums, int k) {
        if (k == 1) return 0;

        int min = Integer.MAX_VALUE;
        int n = nums.length;

        Arrays.sort(nums);
        for (int i = k - 1; i < n; i++) {
            min = Math.min(min, nums[i] - nums[i - k + 1]);
        }
        return min;
    }
}