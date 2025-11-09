package DSA.Bit;

public class OddOrEven {
    public static void OddEven(int n){
         int  bitmask = 1;
         if((n & bitmask )==0){
            System.out.println("even");
         }
         else{
            System.out.println("odd");
         }

    }
    public static void main(String[] args) {
        OddEven(3);
        OddEven(7);
        OddEven(4);


        
    }
    
}
