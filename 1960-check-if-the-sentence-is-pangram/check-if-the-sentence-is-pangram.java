class Solution {
    public boolean checkIfPangram(String sentence) {
        int n = sentence.length();
        if(n<26) return false;
        int[] freq = new int[26];
        for (char ch : sentence.toCharArray()) {
            freq[ch - 'a']++;
        }
        int i = 0;
        while (i < 26) {
            if (freq[i] == 0)
                return false;
            i++;
        }
        return true;
    }
}