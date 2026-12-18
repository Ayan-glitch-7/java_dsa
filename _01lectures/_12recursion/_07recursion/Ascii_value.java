package _01lectures._12recursion._07recursion;

import java.util.ArrayList;

public class Ascii_value {
    public static void main(String[] args) {
        System.out.println(subSequenceASCII("", "abc"));
    }

    static void subSeqASCII(String p, String up) {
        // base case
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        subSeqASCII(p + ch, up.substring(1));
        subSeqASCII(p, up.substring(1));
        subSeqASCII(p + (ch + 0), up.substring(1));
    }

    static ArrayList<String> subSequenceASCII(String p, String up) {
        // base case
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> first = subSequenceASCII(p + ch, up.substring(1));
        ArrayList<String> second = subSequenceASCII(p, up.substring(1));
        ArrayList<String> third = subSequenceASCII(p + (ch + 0), up.substring(1));

        first.addAll(second);
        first.addAll(third);

        return first;
    }
}