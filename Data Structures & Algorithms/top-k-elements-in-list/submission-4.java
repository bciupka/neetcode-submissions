class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer>[] freq = new List[nums.length + 1];

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            List<Integer> cur = freq[e.getValue()];
            if (cur == null) {
                cur = new ArrayList<Integer>();
                freq[e.getValue()] = cur;
            }
            cur.add(e.getKey());
        }

        int[] res = new int[k];

        for (int i = nums.length; i >= 0; i--) {
            List<Integer> cur = freq[i];
            if (cur == null) continue;
            for (int j : cur) {
                res[k - 1] = j;
                k--;
                if (k == 0) {
                    i = 0;
                    break;
                }
            }
        }

        return res;
    }
}
