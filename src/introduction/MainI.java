package introduction;

public class MainI {
    public static void main(String[] args) {
        Plant plant1 = new Plant(); // before passing arguments in constructor i.e, Plant()
        System.out.println(plant1.name); // rose
        System.out.println(plant1.leavesColor); // green
        System.out.println(plant1.bearsFlower); // true

        System.out.println();

        Animal animal1 = new Animal("lion", 4, false);
        // the main purpose of writing this constructor is to save efforts
        System.out.println(animal1.name); // lion
        System.out.println(animal1.legCount); // 4
        System.out.println(animal1.possesHorns); // false



    }
}
class Plant {
    String name;
    String leavesColor;
    boolean bearsFlower;

    Plant() {
        name = "rose";
        leavesColor = "green";
        bearsFlower = true;
    }
    // here we're not using "this" keyword because there are no parameters in the constructor
}
class Animal {
    String name;
    int legCount;
    boolean possesHorns;

    Animal(String name, int legCount, boolean possesHorns) {
        this.name = name;
        this.legCount = legCount;
        this.possesHorns = possesHorns;
    }

    // "this" keyword is used in this constructor to avoid the conflict b/w the parameters naming and property naming
    // since we're naming the parameters same as the properties it will throw an error w/o "this" keyword
    // if you wish not to use "this" then rename name, legCount & possesHorns to something else
}
class Human {
    String name;
    int age;
    static int population;

    Human(String name, int age) {
        this.name = name;
        this.age = age;
        Human.population += 1;
    }
}