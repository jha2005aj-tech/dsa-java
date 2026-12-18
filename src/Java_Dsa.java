//import static java.lang.Integer.parseInt;

class Java_Dsa{
    static void main() {

        String str = "ABC";
        permute(str, "");
}

public static void permute(String str, String ans) {
    if (str.isEmpty()) {
        System.out.println(ans + " " + "once upon a time");
        return;
    }
    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
        String ros = str.substring(0, i) + str.substring(i + 1);// if just one arg in .substring method means that is the beginning index, and it will go to the end of the string.
        permute(ros, ans + ch);
    }
}
}