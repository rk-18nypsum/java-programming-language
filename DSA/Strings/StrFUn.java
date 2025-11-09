package DSA.Strings;
public class StrFUn {
    public static void main(String[] args) {
        String str = "hello world! this is java programming.";
        String result = toUpperCase(str);
        System.out.println(result); // Output: "Hello World! This Is Java Programming."
    }
public static String toUpperCase(String str) {
    StringBuilder sb = new StringBuilder();
    sb.append(Character.toUpperCase(str.charAt(0)));

    for (int i = 1; i < str.length(); i++) {
        if (str.charAt(i - 1) == ' ' && str.charAt(i) != ' ') {
            sb.append(Character.toUpperCase(str.charAt(i)));
        } else {
            sb.append(Character.toLowerCase(str.charAt(i)));
        }
    }

    return sb.toString();
}
}
