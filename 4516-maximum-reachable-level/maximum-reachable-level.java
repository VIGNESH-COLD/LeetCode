class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        boolean b = true;
        while (b) {
            if (x < 70) {
                if (t >= fastRate) {
                    t -= fastRate;
                    x++;
                } else {
                    b = false;
                }
            }
            if (x >= 70) {
                if (t >= slowRate) {
                    t -= slowRate;
                    x++;
                } else {
                    b = false;
                }
            }
        }
        return x>100 ? 100: x;
    }
}