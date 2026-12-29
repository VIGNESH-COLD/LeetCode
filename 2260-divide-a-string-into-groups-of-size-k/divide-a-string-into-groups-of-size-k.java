class Solution {
    public String[] divideString(String s, int k, char fill) {
        int count = (int) Math.ceil((double) s.length() / k);
        String[] arr = new String[count];
        int index = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));
            if (sb.length() == k) {
                arr[index++] = sb.toString();
                sb.setLength(0);
                continue;
            }
        }
        if (sb.length() > 0) {
            while (sb.length() < k) {
                sb.append(fill);
            }
            arr[index] = sb.toString();
        }
        return arr;
    }
}