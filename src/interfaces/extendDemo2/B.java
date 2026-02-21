package interfaces.extendDemo2;

public interface B {
    void greet();
//    void fun(); either provide this default implementation or keep it commented

//    default void fun() {
//        System.out.println("i'm in A");
//    }
}

//this is a special feature
//the original intent behind the interface still remains the same
//the primary motive behind creating this default method was to expand interfaces w/o breaking the existing code

//for example: you add another method w/o a body in an interface
//then you would have to provide body to that interface in all the classes that implements that interface

//the classes overriding methods will always be the priority over a default interface method

//wkt static methods cannot be inherited-> it means they cannot be overriden -> it menas they should always have a body