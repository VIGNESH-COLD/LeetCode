class Solution {
    public long findPermutationDifference(String s, String t) {
        long res = 0;
        List<Integer>[] sa = new ArrayList[26];
        List<Integer>[] ta = new ArrayList[26];
        for (int i = 0; i < 26; i++) {
            sa[i] = new ArrayList<>();
            ta[i] = new ArrayList<>();
        }
        for (int i = 0; i < s.length(); i++) {
            sa[s.charAt(i) - 'a'].add(i);
            ta[t.charAt(i) - 'a'].add(i);
        }
        for (int i = 0; i < 26; i++) {
            for (int j = 0; j < sa[i].size(); j++) {
                res += Math.abs(sa[i].get(j) - ta[i].get(j));
            }
        }
        return res;
    }
}