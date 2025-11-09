package DSA.Strings;

public class StringCompression {

    public static String compress(String str) {
        StringBuilder sb = new StringBuilder();
        int n = str.length();
        for (int i = 0; i < n; i++) {
            char currentChar = str.charAt(i);
            int count = 1;
            while (i < n - 1 && str.charAt(i) == str.charAt(i + 1)) {
                count++;
                i++;
            }
            sb.append(currentChar);
            if (count > 1) {
                sb.append(count);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "aaabbccdee";
        String compressedStr = compress(str);
        System.out.println("Original String: " + str);
        System.out.println("Compressed String: " + compressedStr);
    }
}
