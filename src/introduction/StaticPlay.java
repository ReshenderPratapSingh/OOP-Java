package introduction;
import introduction.MainI;

public class StaticPlay {
    public static void main(String[] args) {
//        understanding "static"
//        created a Human class in MainI -> imported it into this class
//        this human class has one static prop. i.e., population
//        after we made it static it became independent of the objects of Human class
//        now how this static property makes difference?
//        -> its value is either default that of the data type or the last updated value assigned by programmer
//        -> we don't use "this" keyword with properties that are marked "static", we use class name ex: Human.population instead of this.population
//        -> we don't need to pass it in the constructor's argument, but we can update it there ex: Human.population += 1;

        Human human1 = new Human("rish", 19);
        Human human2 = new Human("ravi", 20);
        Human human3 = new Human("ritik", 21);

//        normal prop.
        System.out.println(human1.age); // 19

//        static prop.
        System.out.println(Human.population); // 3 since three objects of human class and same for all

//        updated the value
        Human.population = 5;
        System.out.println(Human.population); // 5

    }
}
