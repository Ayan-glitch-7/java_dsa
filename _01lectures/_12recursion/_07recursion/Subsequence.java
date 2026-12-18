package _01lectures._12recursion._07recursion;

import java.util.ArrayList;

public class Subsequence {
    public static void main(String[] args) {
        // subSeq("", "abc");
        System.out.println(subSequence("", "abc"));
    }

    static void subSeq(String p, String up) {
        // base case
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        subSeq(p + ch, up.substring(1));
        subSeq(p, up.substring(1));
    }

    static ArrayList<String> subSequence(String p, String up) {
        // base case
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> left = subSequence(p + ch, up.substring(1));
        ArrayList<String> right = subSequence(p, up.substring(1));

        left.addAll(right);

        return left;
    }
}