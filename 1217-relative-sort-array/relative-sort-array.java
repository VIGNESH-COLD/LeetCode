class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] freq = new int[1001];
        for (int a : arr1)
            freq[a]++;
        int k = 0;
        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < freq[arr2[i]]; j++) {
                arr1[k++] = arr2[i];
            }
            freq[arr2[i]] = 0;
        }
        for (int i = 0; i < 1001; i++) {
            while (freq[i] > 0) {
                arr1[k++] = i;
                freq[i]--;
            }
        }
        return arr1;
    }
}