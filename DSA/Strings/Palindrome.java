package DSA.Strings;

public class Palindrome {

    
    public static void main(String [] arg){
        String   s = "A man, a plan, a canal: Panama";
        s = s.replaceAll("[ ,:]", "");
        s = s.toLowerCase();

        StringBuilder sb  = new StringBuilder(s);
         int n = sb.length();
         boolean isPalindrome = true;

       for( int i =0; i<sb.length()/2; i++){
        if (sb.charAt(i) != sb.charAt(n-i-1)){
            isPalindrome = false;
        }
        else{
            isPalindrome = true;
        }

    }
    if (isPalindrome) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    
}
}


