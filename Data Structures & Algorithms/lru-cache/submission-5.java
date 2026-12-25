class LRUCache {
    int capacity;
    Map<Integer, Integer> map;
    Deque<Integer> deque;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        deque = new LinkedList<>();
    }
    
    public int get(int key) {
        if (map.containsKey(key)) {
            deque.remove(key);
            deque.addFirst(key);
            return map.get(key);
        }

        return -1;
    }
    
    public void put(int key, int value) {
        if (map.containsKey(key)) {
            deque.remove(key);
        }

        map.put(key, value);
        deque.addFirst(key);

        if (map.size() > capacity) {
            map.remove(deque.getLast());
            deque.removeLast();
        }
    }
}
