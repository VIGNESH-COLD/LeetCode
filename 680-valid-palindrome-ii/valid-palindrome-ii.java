class Solution {
    public boolean case1(String s) {
        int left = 0,right = s.length()-1,count = 0;
        while (left <= right) {
            if (count <= 1 && s.charAt(left) != s.charAt(right)) {
                if (count == 0) {
                    count++;
                    right--;
                    continue;
                }
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean case2(String s) {
        int left = 0,right = s.length() - 1,count = 0;
        while (left <= right) {
            if (count <= 1 && s.charAt(left) != s.charAt(right)) {
                if (count == 0) {
                    count++;
                    left++;
                    continue;
                }
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public boolean validPalindrome(String s) {
            boolean a = case1(s) || case2(s);
            return a;
        }
    }
