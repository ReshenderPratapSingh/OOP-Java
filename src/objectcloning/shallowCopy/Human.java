package objectcloning.shallowCopy;
import java.util.Arrays;
public class Human implements Cloneable{
    int age;
    String name;
    int[] arr;

    public Human(int age, String name) {
        this.age = age;
        this.name = name;
        arr = new int[] {1, 2, 3, 4, 5};
    }
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
        // shallow copy
    }
    @Override
    public String toString() {
        return "{" + "\n" +
                "   age: " + age + "\n" +
                "   name: " + name + "\n" +
                "   arr = " + Arrays.toString(arr) + "\n" +
                "}";
    }
}
