package properties.abstraction;

public abstract class Parent {
    abstract void career(String name);
    abstract void partner(String name);

//    can we have variables over here?
//    yes !

    int age;

    final int VALUE;

    public Parent(int age) {
        this.age = age;
        VALUE = 1234567;
    }

//    can we instantiate abstract class?
//    already answered in the exceptionHandling.Main class

//    can we create a abstract static method within the abstract class?
//    no we cannot, because abstract method needs to be overridden, while
//    static method cannot be overridden

//    can we create a static method within the abstract class?
//    yes we can!, how are we gonna access it ?
//    like any other static method or variable via its class name
    static void greeting() {
        System.out.println("hello main abstract class ka static method hu");
    }

//    can we create normal methods within abstract class?
//    yes we can! how are we gonna access it ?
//    from child class objects
//    kya ham iss method ko override kar sakte hai?
//    haan, agar hame same method subclass main (Son ya Daughter) main banana hai
//    or ham chahate hai ki sub class ke methods hee run ho to ham esey us sub class mein ja kar override kar sakte hai
    void hello() {
        System.out.println("hello main abstract class ka normal method hu");
    }



}
