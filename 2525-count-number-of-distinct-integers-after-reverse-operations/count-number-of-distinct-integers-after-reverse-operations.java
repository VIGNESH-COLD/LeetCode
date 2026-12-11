class Solution {
    public int countDistinctIntegers(int[] nums) {
        int n = nums.length;
        int arr[] = new int[2 * n];
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
        }
        for (int i = 0; i < n; i++) {
            int value = nums[i];
            while (value > 0) {
                int digit = value % 10;
                arr[i + n] = arr[i + n] * 10 + digit;
                value /= 10;
            }
        }
        for (int i = 0; i < 2 * n; i++) {
            set.add(arr[i]);
        }
        return set.size();
    }
}