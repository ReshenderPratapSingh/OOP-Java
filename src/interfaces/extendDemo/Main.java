package interfaces.extendDemo;

public class Main implements B{
//    "implements" is only for classes to interfaces
//    interface to interface inheritance its "extends"
    @Override
    public void fun() {
        System.out.println("hello i'm A's abstract method");
    }
    @Override
    public void greet() {
        System.out.println("hello i'm B's abstract method");
    }
}
