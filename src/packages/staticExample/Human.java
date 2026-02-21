package packages.staticExample;

public class Human {
    int age;
    String name;
    int salary;
    boolean married;
//     a property that is same for all the objects (humans here): population
//     means properties that aren't related to one object, but they common to all the objects of that class
//     such properties are declared as static
    static long population;

    static void message() {
        System.out.println("hello gyus!");
//        System.out.println(this.name); error: this is used to reference an object while message() being static(part of the class) cannot be used to point an object
    }

    Human(int age, String name, int salary, boolean married) {
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.married = married;
//        this.population += 1;
//        this keyword is used for object reference like kunal, rahul, arpit etc
//        but in our case population is independent of any object its value will be same for each object
//        thus, although it can work with 'this' keyword we replace it with its class name as per convention
        Human.population += 1; // Human.population = Human.population + 1;
    }
}