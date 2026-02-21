package interfaces.extendDemo2;

public class Main implements A, B {
    @Override
    public void greet() {
        System.out.println("hello i'm B's abstract method");
    }
    @Override
    public void fun() {

    }

//    @Override
//    private void method() {
//
//    }
//    error: nothing less restrictive is allowed
//    wkt interface's methods are public by default so nothing less than default would remove the error
//    but there exist no modifier that has greater access than public

    public static void main(String[] args) {
        Main obj = new Main();
        A.greeting();
    }

}
