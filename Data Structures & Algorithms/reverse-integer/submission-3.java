class Solution {
    public int reverse(int x) {
        long res = rec(x, 0L);
        if (res > Integer.MAX_VALUE || res < Integer.MIN_VALUE) {
            return 0;
        }

        return (int) res;
    }

    private long rec(int cur, long res) {
        if (cur == 0) {
            return res;
        }

        int digit = cur % 10;
        res = res * 10 + digit;
        cur = cur / 10;

        return rec(cur, res);
    }
}
