package LINKEDLIST;

public class LinkedList {
    public static class Node{
        int data; 
        Node next;

        public Node( int data){
            this.data = data;
            this.next = null;

        }
    }
    public static Node head;
    public static Node tail;
    public static int size;
    public  void addFirst (int data){
        // step 1 create new node
        Node newNode = new Node(data);
        size++;
        if( head == null){
            head = tail = newNode;
            return;
        }
       // step 2 = newNode next = head
        newNode.next = head; // this is the linking of one node to next node
        head = newNode;
    }
    public void addLast(int data){ //ADDING TO LST
        Node newNode = new Node(data);
        size++;
        if( head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        tail= newNode;

            
        }
        public void add(int idx, int data){// add to. middle
            if(idx==0){
                addFirst(data);
                return;
            }
            size++;
            Node newNode = new Node (data);
            Node temp = head;
            int i = 0;

            while (i<idx-1){
                temp = temp.next;
                i++;

            }
            // i = idx-1; temp ->prev
            newNode.next= temp.next;
            temp.next= newNode;

        }
        public  int removeFirst(){
            if(size==0){
                System.out.println("ll is empty");
                return Integer.MAX_VALUE;
            }
            else if (size==1){
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }
            int val = head.data;
            head = head.next;
            size--;
            return val;
        } 
        public int removeLast(){
            if(size==0){
                System.out.println("ll is empty");
                return Integer.MAX_VALUE;

            }else if(size==1){
                int val = head.data;
                head =tail = null;
                size = 0;
                return val;
            }
            //prev : i= size-2
            Node prev = head ;

            for( int i =0; i<size-2;i++){
                prev = prev.next;
            }
            int val = prev.next.data; // tail data
            prev.next= null;
            size--;
            return val;

        }
        public void Print(){
            if(head == null){
                System.out.println("LL is empty");
                return;

            }
            Node temp = head; 
            while(temp != null){
                System.out.print(temp.data+"->");
                temp = temp.next;
            }
            System.out.println("null");

        }
        public void reverse(){
            Node prev  = null;
            Node curr = tail = head;
            Node next;

            while(curr != null){
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;

            }
            head = prev;
        }

    

    public static void main(String[] args) {
        LinkedList ll  = new LinkedList();
        ll.Print();

        ll.addFirst(3);
        ll.Print();
        ll.addFirst(2);
        ll.Print();
        

        ll.addFirst(1);
        ll.Print();

        ll.addLast(5);
        ll.Print();
        ll.addLast(8);
        ll.Print();
        ll.add(2,9);
         ll.Print();
         ll.removeFirst();
        
         System.out.println("size of my linked list is " + size);
         ll.Print();
        
    }


    
}
