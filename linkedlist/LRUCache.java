package linkedlist;

import java.util.HashMap;
import java.util.Map;

class LRUCache {

    static class  Cache {

        class Node {
            int key;
            int value;
            Node next;
            Node previous;

            public Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        int capacity;
        Map<Integer, Node> map;
        Node head;
        Node tail;

        public Cache(int capacity) {
            this.capacity = capacity;
            map = new HashMap<>(capacity);
            this.head = new Node(0, 0);
            this.tail = new Node(0, 0);
            head.next = tail;
            tail.previous = head;
        }

        public int get(int key) {

            if (!map.containsKey(key)) {
                return -1;
            }

            Node node = map.get(key);
            remove(node);
            addToFront(node);

            return map.get(key).value;
        }

        public void put(int key, int value) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                remove(node);
                map.remove(key);
            }

            Node node = new Node(key, value);
            addToFront(node);
            map.put(key, node);

            if (map.size() > capacity) {
                Node removedNode = tail.previous;
                remove(removedNode);
                map.remove(removedNode.key);
            }
        }

        private void addToFront(Node node) {      // h node firstnode   t

            Node firstNode = head.next;
            node.next = firstNode;
            node.previous = head;
            head.next = node;
            firstNode.previous = node;
        }

        private void remove(Node node) {  // h node   t
            Node nextNode = node.next;
            Node previosNode = node.previous;

            previosNode.next = nextNode;
            nextNode.previous = previosNode;
        }
    }

    public static void main(String[] args) {
        Cache cache = new Cache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1));
        cache.put(3, 3);
        System.out.println(cache.get(2));
        cache.put(4, 4);
        System.out.println(cache.get(3));
        System.out.println(cache.get(4));

    }
}
