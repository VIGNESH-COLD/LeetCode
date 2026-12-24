class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int total = 0, sum = 0;
        map.put(0, 1);
        for (int i : nums) {
            sum += i;
            int comp = sum - k;
            if (map.containsKey(comp)) {
                total += map.get(comp);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return total;
    }
}