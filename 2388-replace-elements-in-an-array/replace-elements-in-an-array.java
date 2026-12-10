class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int[] a : operations) {
            int o = a[0];
            int n = a[1];

            int index = map.get(o);
            nums[index] = n;

            map.remove(o);
            map.put(n, index);
        }
        return nums;
    }
}