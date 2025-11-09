package DSA;

public class PairArray {
    public static void Printpairs(int num[]){
        int tp = 0;
        for (int i = 0; i<num.length; i++){
            int curr = num[i];
            for (int j = i+1; j<num.length;j++){
                System.out.print(("(" +curr+ ","  + num[j] + ")"));
                tp++;
                
            }
            System.out.println();
        }
        System.out.println("Total pairs: " + tp);
    }
    public static void main(String[] args) {
        int number[] = { 2,4,6,8,3,5,9};
        Printpairs(number);

        

    }
    
}
