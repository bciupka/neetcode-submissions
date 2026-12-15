class Solution {
    public int getSum(int a, int b) {
        int res = 0;
        int buf = 0;

        for (int i = 0; i < 32; i++) {
            int i1 = (a >> i) & 1;
            int i2 = (b >> i) & 1;

            res |= (i1 ^ i2 ^ buf) << i; 
            buf = (i1 & i2) | ((i1 | i2) & buf);
        }
        
        return res;
    }
}
