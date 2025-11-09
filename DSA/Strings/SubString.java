package DSA.Strings;

public class SubString {

    public static String subStr(String str, int start, int end) {
        String subStr = "";
        for (int i = start; i < end && i < str.length(); i++) {
            subStr += str.charAt(i);
        }
        return subStr;
    }

    public static void main(String[] args) {
        String str = "Rajeev Singh";
        System.out.println(subStr(str, 0, 4));
    }
}
