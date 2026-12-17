class LRUCache {
    class Node{
        int key;
        int val;
        Node next;
        Node prev;

        Node(int key,int val){
            this.key=key;
            this.val=val;
        }
    }
    private int capacity;
    private HashMap <Integer,Node> map;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity= capacity;
        map=new HashMap <>();
        head=new Node(0,0);
        tail=new Node(0,0);
        head.next=tail;
        tail.prev=head;
    }

    private void remove(Node node){
        node.prev.next=node.next;
        node.next.prev=node.prev;
    }

    private void insert(Node node){
        Node nextNode=head.next;
        head.next=node;
        node.prev=head;
        node.next=nextNode;
        nextNode.prev=node;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        else {
            Node node=map.get(key);
            remove(node);
            insert(node);
            return node.val;
        }
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node=map.get(key);
            node.val=value;
            remove(node);
            insert(node);
        }
        else {
            if(map.size() == capacity){
                Node lru=tail.prev;
                remove(lru);
                map.remove(lru.key);
            }

            Node newNode= new Node(key,value);
            insert(newNode);
            map.put(key,newNode);
        }
        
    }
}
