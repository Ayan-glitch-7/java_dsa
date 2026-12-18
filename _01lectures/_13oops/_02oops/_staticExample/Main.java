package _01lectures._13oops._02oops._staticExample;

public class Main {
    public static void main(String[] args) {
        Human ayan = new Human(21, "Ayan", 100000, false);

        Human shivam = new Human(23, "Shivam", 90000, false);

        System.out.println(ayan.name);
        System.out.println(shivam.name);

        System.out.println(Human.population);
        System.out.println(Human.population);
    }
}