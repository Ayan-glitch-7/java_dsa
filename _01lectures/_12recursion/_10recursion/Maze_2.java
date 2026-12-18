package _01lectures._12recursion._10recursion;

import java.util.ArrayList;

public class Maze_2 {
    public static void main(String[] args) {
        // System.out.println(countDiagnol(3, 3));

        // pathDiagnol("", 3, 3);

        System.out.println(pathDiagnolRet("", 3, 3));
    }

    static int countDiagnol(int r, int c) {
        // base case
        if (r == 1 || c == 1) {
            return 1;
        }

        int f = countDiagnol(r - 1, c);
        int s = countDiagnol(r, c - 1);
        int t = countDiagnol(r - 1, c - 1);

        return f + s + t;
    }

    static void pathDiagnol(String p, int r, int c) {
        // base case
        if (r == 1 && c == 1) {
            System.out.println(p);
            return;
        }

        if (r > 1) {
            pathDiagnol(p + 'V', r - 1, c);
        }

        if (c > 1) {
            pathDiagnol(p + 'H', r, c - 1);
        }

        if (r > 1 && c > 1) {
            pathDiagnol(p + 'D', r - 1, c - 1);
        }
    }

    static ArrayList<String> pathDiagnolRet(String p, int r, int c) {
        // base case
        if (r == 1 && c == 1) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> ans = new ArrayList<>();

        if (r > 1) {
            ans.addAll(pathDiagnolRet(p + 'V', r - 1, c));
        }

        if (c > 1) {
            ans.addAll(pathDiagnolRet(p + 'H', r, c - 1));
        }

        if (r > 1 && c > 1) {
            ans.addAll(pathDiagnolRet(p + 'D', r - 1, c - 1));
        }

        return ans;
    }
}
