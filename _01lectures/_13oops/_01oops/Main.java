package _01lectures._13oops._01oops;

public class Main {
    public static void main(String[] args) {

        // store 5 roll nos
        int[] numbers = new int[5];

        // store 5 names
        String[] names = new String[5];

        // data of 5 students
        int[] rollNo = new int[5];
        String[] name = new String[5];
        float[] marks = new float[5];

        Student[] students = new Student[5];

        // just declaring
        // Student ayan;
        // ayan = new Student();

        Student ayan = new Student(10, "Ayan", 90.01f);
        Student aditi = new Student(17, "Aditi", 90.001f);

        // ayan.rollNo = 7;
        // ayan.name = "Mohd Ayan";
        // ayan.marks = 89.5f;

        // System.out.println(ayan.rollNo);
        // System.out.println(ayan.name);
        // System.out.println(ayan.marks);

        ayan.changeName("Aditi");
        ayan.greet();

        Student random1 = new Student(ayan);
        System.out.println(random1.name);

        Student random2 = new Student();
        System.out.println(random2.name);

        Student one = new Student();
        Student two = one;

        one.name = "Something";

        System.out.println(two.name);
    }
}

// create a class
class Student {
    int rollNo;
    String name;
    float marks;

    void greet() {
        System.out.println("Hello " + name);
    }

    void changeName(String newName) {
        name = newName;
    }

    // we need a way to add values of above properties object by object
    // we need one word to access every object

    // Student() {
    // this.rollNo = 10;
    // this.name = "Ayan";
    // this.marks = 90.01f;
    // }

    Student(int rollNo, String name, float marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Student shivam = new Student(7, "Shivam", 80.01f);
    // here this will be replaced withh shivam
    Student(Student other) {
        this.rollNo = other.rollNo;
        this.name = other.name;
        this.marks = other.marks;
    }

    Student() {
        // this is how you call a constructor from another constructor
        // internally : new Student(15, " default person", 100.0f)
        this(15, "default person", 100.0f);
    }
}