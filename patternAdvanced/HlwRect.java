package patternAdvanced;
import java.util.Scanner;


public class HlwRect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row");
        int row = sc.nextInt();
        System.out.println("Enter col");
        int col = sc.nextInt();

        // outer loop (for each row or line)
        for (int i =0; i<=row; i++){
            // inner loop(for each column)
        // we call it cell -(i,j);
            for (int j= 0; j<=col; j++){

                if(i==0 || i==row || j==0 || j==col){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
            }
            
        }

        System.out.println();

        
    }

    
}
}
