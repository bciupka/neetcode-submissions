class Solution {
    public int reverse(int x) {
        if (x == Integer.MIN_VALUE) return 0;
        
        int multi = 1;
        if (x < 0) {
            multi = -1;
            x *= -1;
        }

        long res = Long.parseLong(new StringBuilder(Integer.toString(x)).reverse().toString());

        if (res > Integer.MAX_VALUE) {
            return 0;
        }


        return (int) res * multi;

    }
}
