class Solution {
    public boolean iso(String s1, String s2) {
        int[] m1 = new int[26];
        int[] m2 = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            int c1 = s1.charAt(i) - 'a';
            int c2 = s2.charAt(i) - 'a';

            if (m1[c1] != m2[c2])
                return false;

            m1[c1] = m2[c2] = i + 1;
        }
        return true;
    }

    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> res = new ArrayList<>();
        int n = words.length;
        for (int i = 0; i < n; i++) {
            if (iso(words[i], pattern)) {
                res.add(words[i]);
            }
        }
        return res;
    }
}