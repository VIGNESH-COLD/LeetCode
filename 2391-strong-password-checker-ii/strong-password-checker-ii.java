class Solution {
    public boolean strongPasswordCheckerII(String password) {
        int n = password.length();
        if (n < 8)
            return false;
        boolean lower = false, upper = false, digit = false, special = false, same = false;
        for (int i = 0; i < n; i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            } else if (Character.isLowerCase(ch)) {
                lower = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                special = true;
            } else if (Character.isDigit(ch)) {
                digit = true;
            }

            if (i < n - 1 && password.charAt(i) == password.charAt(i + 1)) {
                return false;
            }
        }
        return upper && lower && special && digit;
    }
}