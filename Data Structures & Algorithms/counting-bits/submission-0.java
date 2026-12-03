class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];

        for(int i = 0; i <= n; i++) {
            res[i] = count(i);
        }

        return res;
    }

    private int count(int i) {
        int res = 0;
        for (int j = 0; j < 32; j++) {
            if ((i & 1) != 0) {
                res++;
            }

            i >>= 1;
        }

        return res;
    }
}
