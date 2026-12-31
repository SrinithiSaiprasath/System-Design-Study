import java.util.*;

public class lrucache {
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(3, 3);
        System.out.println(cache.get(1)); // Output: 1
        cache.put(4, 4); // This will evict key 2
        System.out.println(cache.get(2)); // Output: -1 (not found)
        System.out.println(cache.get(3)); // Output: 3
        System.out.println(cache.get(4)); // Output: 4
    }
}

class Node {
    int key;
    int value;
    Node next;
    Node prev;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}

class LRUCache {
    private int capacity;
    private Map<Integer, Node> Map;
    private Node head;
    private Node tail;

    LRUCache(int capaciy) {
        this.capacity = capacity;
        this.Map = new HashMap<>();
        this.head = new Node(-1, -1);
        this.tail = new Node(-1, -1);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    int get(int key) {
        if (Map.containsKey(key)) {
            return -1;
        }
        Node node = Map.get(key);
        remove(node);
        add(node);
        return node.value;
    }

    void put(int key, int value) {
        if (Map.containsKey(key)) {
            Node old = Map.get(key);
            remove(old);
        }
        Node node = new Node(key, value);
        Map.put(key, node);
        add(node);

        if (Map.size() > capacity) {
            Node tailNode = tail.prev;
            remove(tailNode);
            Map.remove(tailNode.key);
        }
    }

    private void add(Node node) {
        Node next = head.next;
        head.next = node;
        node.prev = head;
        node.next = next;
        next.prev = node;
    }

    private void remove(Node node) {
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;

    }
}