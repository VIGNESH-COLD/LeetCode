class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (freq[ch - 'a'] == 0)
                count++;
            freq[ch - 'a']++;
        }
        Arrays.sort(freq);
        int i = 0, res = 0;
        while (count > k) {
            if (freq[i] != 0) {
                res += freq[i];
                count--;
            }
            i++;
        }
        return res;
    }
}