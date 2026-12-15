class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int n = nums.length;
        List<Integer> list = new ArrayList<>();
        int[] freq = new int[(int) Math.pow(10, 5) + 1];

        for (int i = 0; i < n; i++) {
            freq[nums[i]]++;
            if (freq[nums[i]] == 2) {
                list.add(nums[i]);
            }
        }
        return list;
    }
}