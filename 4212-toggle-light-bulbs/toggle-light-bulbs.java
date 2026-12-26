class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < bulbs.size(); i++) {
            freq[bulbs.get(i)]++;
        }
        for (int i = 1; i < 101; i++) {
            if (freq[i] % 2 != 0) {
                list.add(i);
            }
        }
        return list;
    }
}