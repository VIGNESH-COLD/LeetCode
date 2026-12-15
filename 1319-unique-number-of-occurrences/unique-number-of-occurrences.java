class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int[] freq = new int[2002];
        int[] f = new int[2002];
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            freq[arr[i] + 1000]++;
        }
        for (int i = 0; i < 2002; i++) {
            if (freq[i] > 0) {
                f[freq[i]]++;
                if (f[freq[i]] > 1) {
                    return false;
                }
            }
        }
        return true;
    }
}