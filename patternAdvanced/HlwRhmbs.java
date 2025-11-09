package patternAdvanced;

import java.util.Scanner;

public class HlwRhmbs {
    public static void Rhombus(int n){
        // for line or row

        for ( int i = 1; i<=n; i++){
            //inneer loop,space logic 
            for ( int j = 1; j<=n-i+1; j++){
                System.out.print(" ");
            }
            //star logic
            for (int j =1;j<=n; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

    }


    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);

        System.out.println("enter the valule of n");

        int n = sc.nextInt();
        Rhombus(n);
    }
    
}
