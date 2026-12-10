class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int[] resArray = new int[n + 1];

        for (int i = 0; i < n; i++) {
            resArray[nums[i]]++;
        }

        for (int i = 0; i < n + 1; i++) {
            if (resArray[i] == 0) return i;
        }

        return -1; 

    }
}
