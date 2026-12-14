class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0, r = 0, n = nums.length, count0 = 0,max = Integer.MIN_VALUE;
        for (; r < n; r++) {
            if (nums[r] == 0)
                count0++;
            while (count0 > k) {
                if (nums[l] == 0)
                    count0--;
                l++;
            }
            max = Math.max(max, r - l + 1);
        }
        return max;
    }
}