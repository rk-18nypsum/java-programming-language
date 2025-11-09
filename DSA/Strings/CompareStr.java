package DSA.Strings;

public class CompareStr {
    public static void main(String[] args) {
        String names[] = {"Rajeev", "Rahul", "Trisha"};
         String largest= names[0];
        for( int i = 0; i<names.length; i++){
            if(largest.compareTo (names[i])<0){
                largest = names[i];
            }
        }
        System.out.println("my largest string is : " +largest);
        
    }
    
}
