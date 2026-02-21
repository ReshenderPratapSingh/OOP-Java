package properties.abstraction;

public class Son extends Parent {
    @Override
    public void career(String name) {
        System.out.println("I want to be a " + name);
    }

    @Override
    public void partner(String name) {
        System.out.println("I love " + name + " she's " + age);
    }

    public Son(int age) {
        super(age);
    }
}
