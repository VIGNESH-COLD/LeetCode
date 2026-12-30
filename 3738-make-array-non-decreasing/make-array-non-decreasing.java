class Solution {
    public int maximumPossibleSize(int[] nums) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(nums[0]);
        for (int i = 1; i < nums.length; i++) {
            if (stack.peek() <= nums[i]) {
                stack.push(nums[i]);
            }
        }
        return stack.size();
    }
}