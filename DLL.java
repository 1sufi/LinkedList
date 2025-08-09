public class DLL {
    private Node head;


    public void insertFirst(int data) {
        Node newNode= new Node(data);
        newNode.next=head;
        newNode.prev=null;
        if (head != null) {
            head.prev= newNode;
        }
        head=newNode;
    }   

    public void insertEnd(int data) {
        Node newNode=new Node(data);
        if (head == null) {
            insertFirst(data);
            return;
        }
        Node current = head;
        while(current.next!=null) {
            current = current.next;
        }
        current.next=newNode;
        newNode.prev=current;
        newNode.next=null;
        
    }
    private class Node {
        int data;
        Node next;
        Node prev;

        public  Node(int data) {
            this.data = data;
            
        }
        public Node(int data, Node next, Node prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }
    public static void main(String[] args) {
        DLL dll = new DLL();
        dll.insertFirst(10);
        dll.insertFirst(20);
        dll.insertFirst(30);
        dll.insertEnd(40);
        dll.insertEnd(50);
        
        Node current = dll.head;
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
        System.out.println("null");
    }
    
}
