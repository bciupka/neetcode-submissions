class Solution {
    public int getSum(int a, int b) {
        int res = 0;
        int buf = 0;

        for (int i = 0; i < 32; i++) {
            System.out.println(Integer.toBinaryString(res));
            int i1 = (a >> i) & 1;
            int i2 = (b >> i) & 1;

            if ((i1 & i2) == 1
                || (buf & (i1 | i2)) == 1) {
                if ((i1 & i2 & buf) == 1) {
                    res |= (1 << i);
                }
                buf = 1;
                continue;
            }

            res |= ((i1 | i2 | buf) << i);
            buf = 0;
        }

        return res;
    }
}
