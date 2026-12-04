class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        int offset = 1;

        for (int i = 1; i <= n; i++) {
            offset = offset * 2 == i ? i : offset;
            res[i] = 1 + res[i - offset];
        }

        return res;
        
    }
}
