class Solution {
    public int solve(int[] nums, int x) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= x)
                count++;
        }
        return count;
    }

    public int specialArray(int[] nums) {
        int low = 1;
        int high = 1000;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int count = solve(nums, mid);
            if (count == mid) {
                return count;
            } else if (count > mid) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}