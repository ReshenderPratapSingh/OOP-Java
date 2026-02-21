package packages.staticExample;

public class Main {
    public static void main(String[] args) {

        // since exceptionHandling.Main and Human are in the same package so, no need to write import statement

        Human kunal = new Human(19, "kunal", 15000, false);
        Human rahul = new Human(20, "rahul", 20000, true);
        Human arpit = new Human(18, "arpit", 19000, true);
        System.out.println(kunal.salary);
//        System.out.println(kunal.population);
//        so when you are accessing or modifying a static variable don't do it by object reference(name)
//        convention is do it by class name
//        static variables aren't dependent on objects so even if you comment out all the above objects it will still give you the value '
        System.out.println(Human.population);
        fun();
//        fun2(); // error: since non-static and also w/o an object(instance)
//        to run error free make an object
        Main obj1 = new Main();
        obj1.fun2();
    }
    static void fun() {
//         this will give error because its a non-static method that we're trying to access in static fn
//         in order to access it within a static fun() we have to specify the instance greeting() belongs to

//        greeting();

//         story time: so when code runner reaches greeting and enquired greeting() about its object's whereabouts
//         greeting() is like ummmm...sorry... i don't have an object. code runner is like no sorry-worry
//         first you're a non-static method and on top of that you don't have an object so, i'm sorry i can't allow you
//         so this is the reason why we can't call a non-static w/o an object at first place

//         so greeting said okay i'll get an object

        Main obj = new Main();
        obj.greeting();

    }
    // if you're not putting it inside static context then in the end an object will be created for it because everything goes inside main() fn
    void fun2() {
        greeting(); // object for fun2() will be created
    }
    void greeting() {
        System.out.println("hello world!");
    }
}
