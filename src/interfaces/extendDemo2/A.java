package interfaces.extendDemo2;

public interface A {

//    providing default implementation
    default void fun() {
        System.out.println("hello form interface A");
    }
    static void greeting() {
        System.out.println("hello i'm static method within interface A");
    }
    default void method() {
        System.out.println("hello i'm private fn in A");
    }
}
