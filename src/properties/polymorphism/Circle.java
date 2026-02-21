package properties.polymorphism;

public class Circle extends Shapes {
    @Override
    void area() {
        System.out.println("area: pi * r * r");
    }
}
