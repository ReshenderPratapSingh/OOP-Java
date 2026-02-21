package introduction;

public class StaticPlayI {
    public static void main(String[] args) {
//        calling a non-static fn from satic context
//        greet(); //error: Non-static method 'greet()' cannot be referenced from a static context

//        how to resolve the above error?
//        there are two ways:
//        1> make greet() static
//        2> assign greet() some object

//        approach 1
        greetI();

//        approach2
        StaticPlayI obj = new StaticPlayI();
        obj.greetII();
    }
    void greet() {
        System.out.println("main na to static hu na hee merepe object hai");
    }
    static void greetI() {
        System.out.println("main to static hu, arram se chal jaoonga");
    }
    void greetII() {
        System.out.println("main static nahi hu par mere pass object hai to main bhi chal jaaonga");
    }
}
