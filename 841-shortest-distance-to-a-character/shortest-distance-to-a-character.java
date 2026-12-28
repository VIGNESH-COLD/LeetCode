class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] forward = new int[n];
        int[] backward = new int[n];
        Arrays.fill(forward, Integer.MAX_VALUE);
        Arrays.fill(backward, Integer.MAX_VALUE);
        int letter = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                while (letter < i) {
                    forward[letter] = Math.abs(i - letter);
                    letter++;
                }
                if (letter == i) {
                    forward[letter++] = 0;
                }
            }
        }
        letter = n - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == c) {
                while (letter > i) {
                    backward[letter] = Math.abs(i - letter);
                    letter--;
                }
                if (letter == i) {
                    backward[letter--] = 0;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            forward[i] = Math.min(forward[i], backward[i]);
        }
        return forward;
    }
}