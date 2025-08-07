import java.util.HashMap;

public class LRUCaching {

    public static class Node {
        int k, v;
        Node prev, next;
        Node(int k, int v) {
            this.k = k;
            this.v = v;
        }
    }

    int capacity;
    HashMap<Integer, Node> map;
    Node dummyhead, dummytail;

    public LRUCaching(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        dummyhead = new Node(-1, -1);
        dummytail = new Node(-1, -1);
        dummyhead.next = dummytail;
        dummytail.prev = dummyhead;
    }

    public void put(int k, int v) {
        if (map.containsKey(k)) {
            Node node = map.get(k);
            node.v = v;           // update value
            remove(node);
            insert(node);
        } else {
            if (map.size() == capacity) {
                remove(dummytail.prev);  // remove least recently used
            }
            Node newnode = new Node(k, v);
            insert(newnode);
        }
    }

    public int get(int k) {
        Node node = map.get(k);
        if (node == null) {
            return -1;
        }
        remove(node);
        insert(node);
        return node.v;
    }

    void insert(Node node) {
        map.put(node.k, node);
        node.next = dummyhead.next;
        node.prev = dummyhead;
        dummyhead.next.prev = node;
        dummyhead.next = node;
    }

    void remove(Node node) {
        map.remove(node.k);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.next = null;
        node.prev = null;
    }
}
