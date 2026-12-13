class Solution {
    public String reverseByType(String s) {
        StringBuilder sb = new StringBuilder();
        Deque<Character> stack1 = new ArrayDeque<>();
        Deque<Character> stack2 = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(Character.isLetter(ch)) stack1.push(ch);
            else stack2.push(ch);
        }
        for(char ch : s.toCharArray()){
            if(Character.isLetter(ch)) sb.append(stack1.pop());
            else sb.append(stack2.pop());
        }
        return sb.toString();
    }
}