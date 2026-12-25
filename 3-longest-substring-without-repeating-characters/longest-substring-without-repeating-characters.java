class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0, right = 0;
        int max = 0, len = 0;
        int[] arr = new int[256];
        for (int i = 0; i < 256; i++) {
            arr[i] = -1;
        }
        while (right < s.length()) {
            if (arr[s.charAt(right)] != -1) {
                if (arr[s.charAt(right)] >= left) {
                    left = arr[s.charAt(right)] + 1;
                }
            }
            len = right - left + 1;
            max = Math.max(max, len);
            arr[s.charAt(right)] = right;
            right++;
        }
        return max;
    }
}