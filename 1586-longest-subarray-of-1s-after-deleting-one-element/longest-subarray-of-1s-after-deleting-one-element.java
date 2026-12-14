class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int l = 0, r = 0;
        int count0 = 0;
        int max = Integer.MIN_VALUE;
        for(; r < n; r++){
            if(nums[r] == 0) count0++;
            if(count0 > 1){
                if(nums[l] == 0) count0--;
                l++;
            }
            if(count0 <= 1) max = Math.max(max, r - l);
        }
        return max;
    }
}