class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        int[] freq = new int[26];
        for (int i = 0; i < allowed.length(); i++) {
            freq[allowed.charAt(i) - 'a']++;
        }
        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            int j = 0;
            for (; j < s.length(); j++) {
                if (freq[s.charAt(j) - 'a'] != 1) {
                    break;
                }
            }
            if (s.length() == j) {
                count++;
            }
        }
        return count;
    }
}