package properties.abstraction;

public class Daughter extends Parent{

    @Override
    public void career(String name) {
        System.out.println("I want to be a " + name);
    }

    @Override
    public void partner(String name) {
        System.out.println("I love " + name + " he's " + age);
    }

    public Daughter(int age) {
        super(age);
    }
}
