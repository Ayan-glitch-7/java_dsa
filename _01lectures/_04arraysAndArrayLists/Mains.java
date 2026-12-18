package _01lectures._04arraysAndArrayLists;

public class Mains {
    public static void main(String[] args) {

        // Q- store a roll.no:
        int a = 19;

        // Q- store a persons name:
        String name = "ayan";

        /*
         * ARRAY SYNTAX:
         * datatype[] variable_name = new datatype[size];
         */

        // Q- store 5 roll.nos:
        // int[] roll_nos1 = new int[5];
        // or directly
        // int[] roll_nos2 = {1, 2, 3, 4, 5};

        int[] roll_nos3; // declaration of array roll_nos3 is getting defined in the stack
        roll_nos3 = new int[5]; // initialization: actually here object is being created in the memory
    }
}