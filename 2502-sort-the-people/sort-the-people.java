class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;
        TreeMap<Integer, String> tree = new TreeMap<>(Collections.reverseOrder());
        String[] res = new String[n];
        for (int i = 0; i < n; i++) {
            tree.put(heights[i], names[i]);
        }
        int i = 0;
        for (String value : tree.values()) {
            res[i] = value;
            i++;
        }
        return res;
    }
}