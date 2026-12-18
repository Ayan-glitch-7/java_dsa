package _01lectures._12recursion._09recursion;

import java.util.ArrayList;

public class Phone_pad {
    public static void main(String[] args) {
        ArrayList<String> ans = pad("", "12");
        System.out.println(ans);
    }

    static ArrayList<String> pad(String p, String up) {
        // Base case
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        // Convert '2' into 2
        int digit = up.charAt(0) - '0';

        ArrayList<String> list = new ArrayList<>();

        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char ch = (char) ('a' + i);
            list.addAll(pad(p + ch, up.substring(1)));
        }

        return list;
    }
}
