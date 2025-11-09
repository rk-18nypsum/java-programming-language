package LINKEDLIST;

public class doublyLL {
    public class Node{
        int data;
         Node prev;
         Node next;
         
         public Node (int data){
            this.data = data;
            this.prev = null;
            this.next = null;
         }

    }
    public Node head;
    public Node tail;
    public int size;
    public void addFirst(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public int removeFirst(){
        if(head == null){
            System.out.println("DLL is empty");
            return Integer.MIN_VALUE;   
        }
        if(size == 1){
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size--;
        return val;
    }

    public void Print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "<->");
            temp = temp.next;
        }
        System.out.println("null"); 
    }

    public static void main(String[] args) {
        doublyLL dl = new doublyLL();
        dl.addFirst(3);
        dl.addFirst(2);
        dl.addFirst(1);     
        dl.Print();
        dl.removeFirst();
        dl.Print();

        
    }
    
}
