class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        List<String> res = new ArrayList<>();
        String[] s1arr = s1.split(" ");
        String[] s2arr = s2.split(" ");
        Map<String, Integer> map = new HashMap<>();
        for (String s : s1arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        for (String s : s2arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        for (String w : map.keySet()) {
            if (map.get(w) == 1) {
                res.add(w);
            }
        }
        return res.toArray(new String[0]);
    }
}