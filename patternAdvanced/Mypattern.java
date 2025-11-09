package patternAdvanced;
import java.util.Scanner;

public class Mypattern {

    public static void Pattern(int n){
        for (int i = 1; i<=n; i++){
            for (int j= 1; j<=i;j++){
                System.out.print("*");

            }
            
            for (int j = 1; j<=2*(n-i); j++){
                System.out.print(" ");
            }

                for (int j=1; j<=i; j++){
                    System.out.print("*");  
                }
          System.out.println();
          



        }




            
          System.out.println();
      
    
}
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("enter the value of n");
        int n = sc.nextInt();
        Pattern(n);
    }
    


}

