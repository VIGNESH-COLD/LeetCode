class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int l = 0, r = 0, n = nums.length, max = Integer.MIN_VALUE, count0 = 0;
        for (; r < n; r++) {
            if (nums[r] == 0)
                count0++;

            while (count0 == 1) {
                if (nums[l] == 0)
                    count0--;
                l++;
            }
            max = Math.max(max, r - l + 1);
        }
        return max;
    }
}