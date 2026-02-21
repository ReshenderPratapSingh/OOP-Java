package properties.polymorphism;

public class Main {
    public static void main(String[] args) {
        Shapes shape = new Shapes();
        Circle circle = new Circle();
        Square square = new Square();
        Triangle triangle = new Triangle();

        shape.area(); // i'm in shapes
        triangle.area(); // area: 0.5 * h * b
        square.area(); // area: side * side
        circle.area(); // area: pi * r * r

        Shapes shape1 = new Square();
        shape1.area(); // actual o/p: area: side * side, expected o/p: i'm in shapes
//        why? bhai shape1 Shapes ka reference variable hai and we know that its the type of reference variable that decides what we've access to
//        let's see why this is happening
//        dynamic dispatch: look at notes

//        if we put final keyword before area() method in the superclass then its subclass methods won't be able to override it
//        error: area() in properties.polymorphism.Triangle cannot override area() in properties.polymorphism.Shapes overridden method is final
    }
}
