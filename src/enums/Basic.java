package enums;

public class Basic {
    enum Week implements A {
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
//        these are enum constants
//        public, static and final
//        since its final you cannot create child enums
//        type is week

        Week() {
            System.out.println("Constructor called for " + this);
        }
//        this is not public or protected, only private or default
//        why? we don't want to create new objects
//        this is not the enum concept thats why

//        internally: its like public static final Week Monday = new Week();

//        enum cannot extend anything and it cannot be a super class either
//        enum can also implement interfaces
//        abstract methods cannot be created here
        @Override
        public void greet() {
            System.out.println("hello i'm an abstract method of A interface overridden by enum Week");
        }
    }

    public static void main(String[] args) {
        Week week;
        week = Week.Monday;
        for(Week day : Week.values()) {
            System.out.println(day);
        }

        System.out.println();
        System.out.println(week);
        System.out.println(week.ordinal()); // returns position of this object in its enum declaration

        Week week1 = Week.Sunday;
        System.out.println(week1.ordinal());

        week.greet();

    }
}
