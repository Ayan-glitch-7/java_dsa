package _01lectures._12recursion._09recursion;

import java.util.ArrayList;

public class Dice {
    public static void main(String[] args) {
        // dice("", 4);
        System.out.println(diceRet("", 4));

        // diceFaces("", 4, 3);
        // System.out.println(diceFacesRet("", 4, 3));
    }

    static void dice(String p, int target) {
        // Base case
        if (target == 0) {
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= 6 && i <= target; i++) {
            dice(p + i, target - i);
        }
    }

    static ArrayList<String> diceRet(String p, int target) {
        // Base case
        if (target == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();

        for (int i = 1; i <= 6 && i <= target; i++) {
            list.addAll(diceRet(p + i, target - i));
        }

        return list;
    }

    static void diceFaces(String p, int target, int face) {
        // Base case
        if (target == 0) {
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= face && i <= target; i++) {
            diceFaces(p + i, target - i, face);
        }
    }

    static ArrayList<String> diceFacesRet(String p, int target, int face) {
        // Base case
        if (target == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();

        for (int i = 1; i <= face && i <= target; i++) {
            list.addAll(diceFacesRet(p + i, target - i, face));
        }

        return list;
    }
}
