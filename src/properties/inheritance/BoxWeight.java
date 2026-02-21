package properties.inheritance;

// since child ("BoxWeight") wants access to all the properties of Box class we use "extends" keyword followed by the parent name ("Box")
public class BoxWeight extends Box{
    double weight = 6;
    double l;

//    constructor w/o "super" keyword
    BoxWeight() {
        this.weight = -1;
        this.l = 4;
    }

//    constructor w/o "super" keyword
    BoxWeight(double weight) {
        this.weight = weight;
    }

//    constructor with "super" keyword
    BoxWeight(double side, double weight) {
        super(side);
        this.weight = weight;
    }

    public BoxWeight(double l, double w, double h, double weight) {
        super(l, w, h);
//        what is this? ans: its saying call the super class (parent class) constructor
//        used to initialise the values in the parent class constructor
//        if super constructor is not present in the subclass then it will cal the default constructor (Box()) of the super class
//        if constructor that takes three arguments is not present in the superclass then it will throw an error
        this.weight = weight;

//        System.out.println(this.weight);
//        System.out.println(super.weight);
//        after creating a weight property in Box class
//        now when you write sout(super.weight); instead of this.weight it refers to the weight property of super class not the child one for which we use "this"
//        System.out.println(super.weight); returns the value of property from super class Box here
//        System.out.println(this.weight); returns the value of property from subclass BoxWeight here
    }

    BoxWeight(BoxWeight other) {
        super(other);
//        other is of BoxWeight type. does BoxWeight type has access to all the Box type properties? Yes it does
//        it calls Box(Box old) where old = other, here very important thing to note is that 'old' is of Box type
//        so you can access all props. from 'other' but if you write old.weight it will throw an error because its of Box type
//        this is just like the  Box box6 = new BoxWeight(10, 20, 30, 40);
//        which says : it's actually the type of the reference variable that determines which member can be accessed not its object type
//        and here this constructor's other is BoxWeight type which the type of obj and the old is of Box type which is type of reference variable
        this.weight = other.weight;
    }

//    to understand polymorphism concept of overriding methods
//    below examples shows that information() [non-static] of BoxWeight overrides the same method in Box class
//    on the other hand the greeting() [static] of BoxWeight doesn't override the same method in the Box class
//    yesa kehte ki it is futile to override the static methods of the parent class in the child class because no matter from which object you call it
//    it's always going to run the parent class method
    @Override
    public void information() {
        System.out.println("Running the BoxWeight");
    }

//    @Override // turns red
    static void greeting() {
        System.out.println("hello i'm a static method in BoxWeight Class");
    }
//    this means there isn't any point of writing this

    public static void main(String[] args) {

//        subclass constructor that takes no argument

        BoxWeight obj1 = new BoxWeight();
        System.out.println(obj1.weight); // -1.0
        System.out.println(obj1.h); // -1.0

//        subclass constructor that takes one argument
        BoxWeight obj2 = new BoxWeight(5);
        System.out.println(obj2.weight); // 5.0
        System.out.println(obj2.h); // -1.0

//        conclusion: when constructor didn't have "super" keyword it was returning the default value (-1) of the properties defined in the parent class

        BoxWeight obj3 = new BoxWeight(2, 50);
        System.out.println(obj3.weight); // 50
        System.out.println(obj3.h); // 2

//        conclusion: when constructor have "super" keyword in it
//        program flow of execution looks for the constructor in the parent class that takes up one argument only
//        returns the value of the properties from that constructor in the parent class

        BoxWeight obj4 = new BoxWeight(1, 2, 3, 4);
//        two o/p:    4.0 form this.weight
//                    5.0 form super.weight

        BoxWeight obj5 = new BoxWeight(obj4);
        System.out.println(obj5.weight); // 4
        System.out.println(obj5.h); // 3

        Box obj6 = new BoxWeight(obj4);
//        System.out.println(obj6.weight); // throws an error, why?
//        it's actually the type of the reference variable that determines which property can be accessed not the type of object
        System.out.println(obj6.h); // 3
    }
}
