package LINKEDLIST;
import java.util.LinkedList;

public class FrameLL {
     public static void main(String[] args) {
        // create a linked list
        LinkedList<Integer> ll = new LinkedList<>();

        //add
        ll.addLast(10);
        ll.addLast(20);
        ll.addLast(0);
        System.out.println(ll);

        //remove
        ll.removeLast();
        System.out.println(ll);
        ll.removeLast();
        System.out.println(ll);
     }
    
}
