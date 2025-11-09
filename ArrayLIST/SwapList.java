package ArrayLIST;
import java.util.*;

public class SwapList {

    public static void Swap(ArrayList<Integer>list, int i, int j ){
        int temp = list.get(i);
        list.set(i,list.get(j));
        list.set(j,temp);
    }

    

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int i =1 , j= 4;
         list.add(45);
    list.add(32);
    list.add(29);
    list.add(37);
    list.add(68);
    Swap(list, i, j);
    System.out.println(list);

    // Ascending sort
    Collections.sort(list);
    
    System.out.println("sorted arraylist:" + list);

    //Descending sort
    Collections.sort(list,Collections.reverseOrder());
    System.out.println("Decending sort: "+ list);



        
    }
   

    
}
