package interfaces;

public class Main {
    public static void main(String[] args) {

//        in inheritance we saw that multiple parent cannot extend to a single child {ex: class A and class B both extended by class C, this isn't allowed with classes}
//        hence we introduced "interface"(replacement of "class") for parents A and B & implements(replacement of "extends") for child C in the above example
//        so, multilevel inheritance functionality in java is achieved by interfaces
//        Engine, Brake, Media are all interfaces
//        interfaces have abstract functions
//        which means their functions will only have a generalised form w/o body
//        body to such functions are provided by their child (Car) / children by overriding them

//        ⭐️IMP: by default the functions are "public" and "abstract"
//               and variables are "final" and "static" by default

//        why final?
//        interfaces doesn't have constructor then how'll you initialise the properties?
//        abstract class can provide the implementation of interfaces but interfaces can't provide implementation of abstract class


//        child ref. var. and child obj.
        Car car = new Car();
        car.acc(); // i accelerate like a normal car
        car.start(); // i start like a normal car
        car.stop(); // i stop like a normal car
        car.brake(); // i brake like a normal car

//        parent ref. var. and child obj.
        Engine carEng = new Car();
        carEng.start(); // i start like a normal car
        carEng.stop(); // i stop like a normal car
        carEng.acc(); // i accelerate like a normal car
        System.out.println(carEng.PRICE); // 78000
//        carEng.brake(); // error: as its not present in the Engine

//        included Media in the interfaces
        Media carMedia = new Car();
        carMedia.stop();
//        wouldn't it be wierd that you stopped the media player and your car stops



    }
}
