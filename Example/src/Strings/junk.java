package Strings;

public class junk {
    public static void main(String[] args) {
        String s = "we l# @*  &come";

        String r = ""; 

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                r += c;
            }
        }

        System.out.println(r);
    }
}