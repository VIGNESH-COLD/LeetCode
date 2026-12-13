class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder sb = new StringBuilder(s.substring(0, k)).reverse();
        sb.append(s.substring(k));
        return sb.toString();
    }
}