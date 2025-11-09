package ArrayLIST;
import java.util.ArrayList;

public class IntroAList {
    public static void main(String[] args) {
        
    

    
    ArrayList<Integer> list = new ArrayList<>(); 

    // adding element
    list.add(30);   //. O(1)
    list.add(2);
    list.add(34);


    // list.add(1,4); // O(n)

    
    // System.out.println(list);

    // // agetting elemnt

    // int a = list.get(2);
    // System.out.println(a);

    // removing element 
    // list.remove(2);
    // System.out.println(list);

    // // setting elemnt at index
    // list.set(2,98);
    // System.out.println(list);

    //contains
    // System.out.println(list.contain);

    // accesing
    // list.get(2); 

    //size of AL

    // System.out.println(list.size());

    // printing array list or itterating 
    for(int i = 0; i<list.size(); i++){
        System.out.print(list.get(i) + " "  );
    }
    System.out.println();
  ArrayList<Integer> list1 = new ArrayList<>(); 
  list1.add(1);
  list1.add(2);
  list1.add(3);
  list1.add(4);
  list1.add(5);

  // reverse
  for( int i = list1.size()-1; i>=0;i--){
    System.out.print(list1.get(i) + " ");
  }
  // max value
  int max = Integer.MIN_VALUE;
  for( int i =0; i<list1.size(); i++){
    if(max<list1.get(i)) max = list1.get(i);

  }
  System.out.println("my max element  is:" + max);
    
    



    }
}
