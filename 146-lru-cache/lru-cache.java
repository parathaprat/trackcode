class Node {

    int key;
    int val; 

    Node next;
    Node prev;

    Node(int key, int val){
        this.key = key;
        this.val = val;
    }
}

class LRUCache {

    Map<Integer, Node> map;

    Node head = new Node(0, 0);
    Node tail = new Node(0, 0);

    int capacity;

    public LRUCache(int capacity) {

        map = new HashMap<>();

        this.capacity = capacity;

        head.next = tail;
        tail.prev = head;
        
    }
    
    public int get(int key) {

        if(!map.containsKey(key)) return -1;

        Node node = map.get(key);
        remove(node);
        insert(node);

        return node.val;
    }
    
    public void put(int key, int value) {

        if(map.containsKey(key)){
            Node node = map.get(key);
            remove(node);
        }
        else if(map.size() == capacity){
            remove(tail.prev);
        }

        Node node = new Node(key, value);

        insert(node);
    }

    public void insert(Node node){

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;

        map.put(node.key, node);
    }

    public void remove(Node node){

        node.prev.next = node.next;
        node.next.prev = node.prev; 

        map.remove(node.key);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */