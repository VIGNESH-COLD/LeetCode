class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        for (char ch : word.toCharArray()) {
            freq[ch - 'a']++;
        }
        int count = 0;
        for (int i = 0; i < chars.length(); i++) {
            count += Math.min(freq[chars.charAt(i) - 'a'], limits[i]);
        }
        return count;
    }
}