class Solution {
    public int maxDistinct(String s) {
        int[] freq = new int[26];
        int count = 0;
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0)
                count++;
        }
        return count;
    }
}