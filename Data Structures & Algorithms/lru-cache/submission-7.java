class LRUCache {
    int cap;
    Map<Integer, Node> map;
    Node left;
    Node right;

    public LRUCache(int capacity) {
        cap = capacity;
        map = new HashMap<>();
        left = new Node();
        right = new Node();
        left.next = right;
        right.prev = left;
    }
    
    public int get(int key) {
        if (map.containsKey(key)) {
            Node cur = map.get(key);
            remove(cur);
            add(cur);
            return cur.val;
        }
        
        return -1;
    }
    
    public void put(int key, int value) {
        Node cur = new Node();
        cur.val = value;
        cur.key = key;

        if (map.containsKey(key)) {
            Node old = map.get(key);
            remove(old);
            map.put(key, cur);
            add(cur);
            return;
        }

        map.put(key, cur);
        add(cur);
        if (map.size() > cap) {
            Node toDel = right.prev;
            remove(toDel);
            map.remove(toDel.key);
        }
    }

    private void add(Node cur) {
        cur.next = left.next;
        cur.prev = left;
        left.next.prev = cur;
        left.next = cur;
    }

    private void remove(Node cur) {
        cur.prev.next = cur.next; 
        cur.next.prev = cur.prev;
    }
}

class Node {
    int val;
    int key;
    Node next;
    Node prev;
}
