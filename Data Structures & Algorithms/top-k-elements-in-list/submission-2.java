class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> set = new ArrayList<>(map.entrySet());
        Collections.sort(set, (b, a) -> a.getValue() - b.getValue());
        int[] res = new int[k];

        for (int i = 0; i < k; i++) {
            res[i] = set.get(i).getKey();
        }


        return res;

        
    }
}
