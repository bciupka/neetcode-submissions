class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            int[] count = new int[26];
            for (char c : s.toCharArray()) {
                count[c - 'a']++;
            }
            String key = Arrays.toString(count);
            List<String> cur = map.getOrDefault(key, new ArrayList<>());
            cur.add(s);

            map.put(key, cur);
        }

        for (List<String> list : map.values()) {
            res.add(list);
        }

        return res;
    }
}
