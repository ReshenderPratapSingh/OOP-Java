package objectcloning.deepCopy;

import java.util.Arrays;

public class Human implements Cloneable {
    int age;
    String name;
    int[] arr;

    public Human(int age, String name) {
        this.age = age;
        this.name = name;
        this.arr = new int[] {1,2,3,4,5};
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        Human twin = (Human) super.clone();
        // twin stores shallow copy as of now
        int[] arr = new int[twin.arr.length];
        // in order to create a deep copy we'll create a new array of length same as arr
        for(int i = 0; i < arr.length; i++) {
            arr[i] = twin.arr[i];
        }
        // we'll insert each element of that arr in this new arr
        twin.arr = arr;
        // now we will change the reference of twin's array to this new array from the original arr
        // so, any changes made to twin's array won't affect the original array as it's not pointing to that array anymore
        return twin;
        // deep copy
    }

    @Override
    public String toString() {
        return "Human{" +
                "   age=" + age +
                "   , name='" + name + '\'' +
                "   , arr=" + Arrays.toString(arr) +
                '}';
    }
}
