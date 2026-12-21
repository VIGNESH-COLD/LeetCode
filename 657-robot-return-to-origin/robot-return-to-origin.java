class Solution {
    public boolean judgeCircle(String moves) {
        int ud = 0;
        int lr = 0;
        for (char ch : moves.toCharArray()) {
            if (ch == 'U')
                ud++;
            if (ch == 'D')
                ud--;
            if (ch == 'L')
                lr--;
            if (ch == 'R')
                lr++;
        }
        return (ud == lr) && (ud == 0);
    }
}