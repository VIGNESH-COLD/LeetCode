class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int sum = 0, count = 0;
        int[] freq = new int[k];
        freq[0] = 1;
        for (int i : nums) {
            sum += i;
            int rem = sum % k;
            if (rem < 0) {
                rem += k;
            }
            count += freq[rem];
            freq[rem]++;
        }
        return count;
    }
}