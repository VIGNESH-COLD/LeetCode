class Solution {
    public int longestPalindrome(String s) {
        int[] freq = new int[128];
        int res = 0, max = 0;
        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }
        boolean odd = false;
        for (int i = 0; i < 128; i++) {
            if (freq[i] % 2 == 0) {
                res += freq[i];
            } else {
                res += freq[i] - 1;
                odd = true;
            }
        }
        return (odd == true) ? res + 1 : res;
    }
}