class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] freq = new int[26];
        int sum = 0;
        for (char i : chars.toCharArray())
            freq[i - 'a']++;
        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            boolean a = true;
            int[] arr = new int[26];
            for (char k : s.toCharArray())
                arr[k - 'a']++;
            for (int j = 0; j < s.length(); j++) {
                if (!(freq[s.charAt(j) - 'a'] >= arr[s.charAt(j) - 'a'])) {
                    a = false;
                    break;
                }
            }
            if (a) {
                sum += s.length();
            }
        }
        return sum;
    }
}