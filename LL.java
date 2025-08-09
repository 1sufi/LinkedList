public class LL {
    private Node head;
   // private Node tail;
    private int size;
    public LL() {
        this.size = 0;
    }
    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value=value;      
        }
        public Node(int value, Node next) {
            this.value=value;
            this.next = next;
        }
    }
    private Node insertRec(int value,int index,Node node) {
        if(index==0) {
            Node newNode = new Node(value,node);
            size++;
            return newNode;
        }
        node.next = insertRec(value,index-1,node.next);
        return node;
    }public void insertRec(int value,int index) {
        head = insertRec(value,index,head);
    }
    public void insertion(int value) {
        Node newNode= new Node(value);
        newNode.next=head;
        head = newNode;
        size+=1;
    }
    public void display() {
        Node current= head;
        while(current !=null) {
            System.out.print(current.value + "->");
            current = current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        LL ll=new LL();
        ll.insertion(10);
        ll.insertion(20);
        ll.insertion(30);
        ll.insertion(40);
        ll.display();
        ll.insertRec(880,2);
        ll.display();
    }
}