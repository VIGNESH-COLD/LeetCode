class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        int n = target.length;
        int[] freq1 = new int[1001];
        int[] freq2 = new int[1001];
        for (int i = 0; i < n; i++) {
            freq1[target[i]]++;
            freq2[arr[i]]++;
        }
        for (int i = 0; i < 1001; i++) {
            if (freq1[i] != freq2[i]) {
                return false;
            }
        }
        return true;
    }
}