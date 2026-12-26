class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        stack.push(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!stack.isEmpty()) {
                if (stack.peek() == ch) {
                    stack.pop();
                    continue;
                }
            }
            stack.push(ch);
        }
        for (char ch : stack) {
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}