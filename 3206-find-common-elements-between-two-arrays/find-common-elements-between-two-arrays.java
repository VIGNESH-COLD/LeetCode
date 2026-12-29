class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int[] freq1 = new int[101];
        int[] freq2 = new int[101];
        int answer1 = 0, answer2 = 0;
        for (int i : nums1) {
            freq1[i]++;
        }
        for (int i : nums2) {
            freq2[i]++;
        }
        for (int i = 0; i < nums1.length; i++) {
            if (freq1[nums1[i]] > 0 && freq2[nums1[i]] > 0) {
                answer1++;
            }
        }
        for (int i = 0; i < nums2.length; i++) {
            if (freq2[nums2[i]] > 0 && freq1[nums2[i]] > 0) {
                answer2++;
            }
        }
        return new int[] { answer1, answer2 };
    }
}