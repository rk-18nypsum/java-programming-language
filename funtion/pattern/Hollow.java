package funtion.pattern;

public class Hollow {
    public static void holllow_rectangle(int totRows,int totCols){
        int i;
        for ( i=1;i<=totRows;i++){
            for (int j=1;j<=totCols;j++){
                if (i==1 || i==totRows || j==1 || j==totCols){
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
        holllow_rectangle(7,4);
}
}
