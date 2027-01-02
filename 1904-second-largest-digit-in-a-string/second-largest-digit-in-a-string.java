class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                int temp = s.charAt(i) - '0';
                if (temp > max1) {
                    max2 = max1;
                    max1 = temp;
                } else if (temp < max1 && temp > max2) {
                    max2 = temp;
                }
            }
        }
        return max2;
    }
}