package lld.lru;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LRUMain {

    public static void main(String[] args) {
        Cache<Integer, String> lruCache = new LRUCache<>(3);
        lruCache.put(1, "A");
        lruCache.put(2, "B");
        lruCache.put(3, "A");
    }
}

abstract class Cache<K, V> {
    protected final Lock lock = new ReentrantLock();
    int capacity;
    Map<K, Node<K, V>> cacheMap;

    Cache(int capacity) {
        this.capacity = capacity;
        this.cacheMap = new HashMap<>();
    }

    abstract V get(K key);

    abstract void put(K key, V value);
}

class LRUCache<K, V> extends Cache<K, V> {
    DoubleLinkedList<K, V> dll;

    LRUCache(int capacity) {
        super(capacity);
        this.dll = new DoubleLinkedList<>();
    }

    @Override
    V get(K key) {
        this.lock.lock();
        try {
            Node<K, V> node = cacheMap.get(key);
            if (node != null) {
                this.dll.moveToFront(node);
                return node.value;
            }
            return null;
        } finally {
            this.lock.unlock();
        }
    }

    @Override
    void put(K key, V value) {
        this.lock.lock();
        try {
            Node<K, V> node = cacheMap.get(key);

            if (node != null) {
                node.value = value;
                this.dll.moveToFront(node);
                return;
            }
            if (this.cacheMap.size() == capacity) {
                Node<K, V> last = this.dll.removeLast();
                this.cacheMap.remove(last.key);
            }
            Node<K, V> newNode = new Node<>(key, value);
            this.cacheMap.put(key, newNode);
            this.dll.addFirstNode(newNode);
        } finally {
            this.lock.unlock();
        }

    }
}

class DoubleLinkedList<K, V> {
    Node<K, V> head;
    Node<K, V> tail;

    DoubleLinkedList() {
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        this.head.next = tail;
        this.tail.prev = head;
    }

    void addFirstNode(Node<K, V> node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    void remove(Node<K, V> node) {
        node.next.prev = node.prev;
        node.prev.next = node.next;
        node.next = null;
        node.prev = null;
    }

    Node<K, V> removeLast() {
        if (this.tail.prev == this.head) {
            return null;
        }
        Node<K, V> last = this.tail.prev;
        this.remove(last);
        return last;
    }

    void moveToFront(Node<K, V> node) {
        remove(node);
        addFirstNode(node);
    }

}

class Node<K, V> {
    K key;
    V value;
    Node<K, V> prev;
    Node<K, V> next;

    public Node(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
