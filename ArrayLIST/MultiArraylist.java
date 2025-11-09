package ArrayLIST;
import java.util.ArrayList;

public class MultiArraylist {
    
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        // list1.add(1);list1.add(2);list1.add(8);
        // list.add(list1);
        ArrayList<Integer> list2 = new ArrayList<>();
        // list2.add(4); list2.add(5); list2.add(13);
        // list.add(list2);
        ArrayList<Integer> list3 = new ArrayList<>();

        // for ( int i=0; i<list.size(); i++){
        //     ArrayList<Integer> currlist = list.get(i);
        //     for( int j =0; j<currlist.size(); j++){
        //         System.out.print(currlist.get(j) +" ");

        //     }
        //     System.out.println();
        // }
       for( int i =1; i<=5; i++){
        list1.add(i*1);
        list2.add(i*2);
        list3.add(i*3);

       }
       list.add(list1);
       list.add(list2);
       list.add(list3);
       System.out.println(list);

    }

}
