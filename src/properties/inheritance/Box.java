package properties.inheritance;

//    we can use "final" keyword to prevent inheritance of Box class by BoxWeight class
public class Box {
    double l;
//    using private keyword allows the Box to forbid the use of len anywhere outside this class
//    private double len;
    double w;
    double h;
    double weight = 5; // to explain "super" key word: let's suppose we have a weight property in Box class
//    now when you write sout(super.weight); instead of this.weight it refers to the weight property of super class not the child one for which we use "this"

    Box() {
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    // cube
    Box(double side) {
        this.l = side;
        this.w = side;
        this.h = side;
    }

    // rectangle
    Box(double l, double w, double h) {
        this.l = l;
        this.w = w;
        this.h = h;
    }

    // copy constructor: passing an old box [receives an object as a parameter]
    Box(Box old) {
        this.l = old.l;
        this.w = old.w;
        this.h = old.h;
    }

    public void information() {
        System.out.println("Running the Box");
    }
//     we can use "final" keyword to prevent overriding of information (parent's method) by information(child's method)

//    to understand polymorphism concept of overriding methods
    static void greeting() {
        System.out.println("hello i'm a static method in Box Class");
    }

    public static void main(String[] args) {

//        object with no arguments passed in the constructor
        Box box = new Box();
        System.out.println(box.l); // -1

//        object with one argument passed in the constructor
        Box cube = new Box(2);
        System.out.println(cube.w); // 2

//        object with three arguments passed in the constructor
        Box rectangle = new Box(2,6,8);
        System.out.println(rectangle.h); // 8

//        copy constructor: taking object as an argument
        Box arbitrary = new Box(rectangle);
        System.out.println(arbitrary.h); // 8

//        calling information() method
        box.information();

//        i'm able to access the len here despite the fact that its private because it's written in the same class where its being called
//        System.out.println(box.len);
    }
}