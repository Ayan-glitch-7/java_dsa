package _01lectures._13oops._07oops._02enums;

public class _01basic {
    enum Week implements _02a {
        // these are enum constants
        // public, static and final
        // since it is final you cannot create child enums
        // type is Week
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;

        // void display();

        Week() {
            System.out.println("constructor called for " + this);
            // this is not public or protected so, only private and default
            // why ? : we dont want to create new objects
            // this is not the enum concept thats why

            // internally : public static final Week Monday = new Week();
        }

        @Override
        public void hello() {
            System.out.println("hey!");
        }
    }

    public static void main(String[] args) {
        Week week;
        week = Week.Monday;

        System.out.println(week);
        System.out.println(week.ordinal());

        for (Week day : Week.values()) {
            System.out.println(day);
        }

        week.hello();
    }
}
