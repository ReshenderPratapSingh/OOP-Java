package properties.inheritance;

public class Main {
    public static void main(String[] args) {
//        Box box = new Box();
//        System.out.println(box.l + " " + box.w + " " + box.h);
//        o/p: -1.0 -1.0 -1.0

//        Box box = new Box(4);
//        System.out.println(box.l + " " + box.w + " " + box.h);
//        o/p: 4.0 4.0 4.0

        Box box = new Box(4.1, 3.4, 5.5);
        System.out.println(box.l + " " + box.w + " " + box.h);
//        o/p: 4.1 3.4 5.5

        Box box1 = new Box(box);
        System.out.println(box.l + " " + box.w + " " + box.h);
//        o/p: 4.1 3.4 5.5

//        after creating a child class : BoxWeight
//        and allowed it the access to all the properties of its parent class using extends keyword followed by parent class name
//        but for 'private len' we can't access its value b'cuz of the private keyword
//        System.out.println(box.len);

        BoxWeight box2 = new BoxWeight();
        System.out.println(box2.h + " " + box2.weight);
//        o/p: -1.0 -1.0

//        if you want to pass these values to properties of parent class as well as child class
//        but you know that you can only
//        so we'll make another constructor in the child class which takes all the paramertes l, w, h, weight
//        this constructor doesn't use classical way of assigning values to the parametrs of the parent class
//        it does that with the help of super(l, w, h) method which orders the flow of program to look for the values of l, w, h in the parent class
        BoxWeight box3 = new BoxWeight(1, 2, 3, 4);
        System.out.println(box3.l + " " +box3.w + " " +box3.h + " " +box3.weight);

//        if you don't include super(l, w, h) constructor {which directs to Box(l, w, h)} in your sub class then it will use the default constructor of the super class which is Box()
//        and o/p: will be: -1.0 -1.0 -1.0 4.0

//        ⭐️a super class cannot access the variables of its subclass
//        ⭐️a subclass can access the variables of its super class until unless there aren't private
//        Box box4 = new Box();
//        System.out.println(box4.weight); // o/p: error
//        BoxWeight box5 = new BoxWeight();
//        System.out.println(box5.weight); // o/p: -1
//        System.out.println(box5.len); // o/p: 0.0 if not private else error

//        ⭐️it's actually the type of the refernce variable that determines which member can be accessed not its object type
        Box box6 = new BoxWeight(10, 20, 30, 40);
        System.out.println(box6.h);
//        System.out.println(box6.weight); //o/p: error

//        ⭐️you cannot have a child reference variable and a parent object, why?
//        so in order to create an object of the child class i've to initialise all of its properties
//        but i'm trying to achieve that from Box's constructor which doesn't know anything about weight
//        and i cannot proceed further until i've initialised all the properties but i'm not allowed to do so
//        hence it will throw an error
//        BoxWeight box7 = new Box(1, 2, 3);
//        another pov kyunki constructor Box class ka hai to Box ki saari properties to initialise hojayeengi
//        par reference variable to BoxWeight class ka iska matalb ye hua ki box7 se weight prop. ko access ko kar sakte hai
//        par wo to initialise hui hee nahi kyunki constructor Box ka tha hence hame error millega

        BoxPrice box7 = new BoxPrice(11, 90, 500);
        System.out.println(box7.cost);
        System.out.println(box7.weight);

        Box.greeting(); // hello i'm a static method in Box Class
        BoxWeight.greeting(); // hello i'm a static method in BoxWeight Class

        Box box8 = new BoxWeight();

//        ⭐️non-static method calling
        box8.information(); // Running the BoxWeight
//        child class ka method run ho raha hai kyunki usne parent class ke method override diya hai

//        ⭐️static method calling
        box8.greeting(); // hello i'm a static method in Box Class
//        parent class ka method run ho raha hai kyunki static method cannot be overridden

        Box box10 = new BoxWeight();
        System.out.println(box10.weight);
        System.out.println(box10.l);
    }
}
