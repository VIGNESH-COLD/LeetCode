class Solution {
    public int[] diStringMatch(String s) {
        int I = 0;
        int D = s.length();
        int[] arr = new int[s.length() + 1];
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'I') {
                arr[i] = I;
                I++;
            } else {
                arr[i] = D;
                D--;
            }
        }
        arr[arr.length - 1] = D;
        return arr;
    }
}