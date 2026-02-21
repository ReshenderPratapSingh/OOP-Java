package interfaces.nested;

public class A {
//    nested interface
    public interface NestedInterface {
        boolean isOdd(int num);
    }
}
class B implements A.NestedInterface {
    @Override
    public boolean isOdd(int num) {
        return (num & 1) == 1;
    }
}
//nested interface can declared as public, private & protected
//but the top level interface has to be declared as public or default