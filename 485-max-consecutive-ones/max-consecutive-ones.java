class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = Integer.MIN_VALUE, count = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (i < n && nums[i] == 1) {
                count++;
                i++;
            }

            max = Math.max(max, count);
            count = 0;
        }
        return max;
    }
}