package generics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomGenArrayList<T> {
//    private T[] arr;
    private Object[] arr;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    CustomGenArrayList() {
//        this.arr = new T[DEFAULT_SIZE];
//        Type parameter 'T' cannot be instantiated directly
//        why?
//        to implement generics java compiler applies 'type erasure'
//        it replaces all the type parameters in generics type with their bounds if their type parameters are unbounded
//        therefore produced byte code contains only classes, interfaces and methods
//        at runtime byte code gets executed
//        so, when you want to create an object it's like what is 'T'? what object do you want me to create for this
//        that's why you cannot create an instance of generics type because byte code has no idea about it at run time
        this.arr = new Object[DEFAULT_SIZE];
    }

    public void add(T num) {
        if(isFull()) {
            resize();
        }
        arr[size++] = num;
    }
    boolean isFull() {
        return arr.length == size;
    }
    private void resize() {
        Object[] temp = new Object[2 * arr.length];
        for(int i=0; i<arr.length; i++) {
            temp[i] = arr[i];
        }
        arr = temp;
    }
    //    public void remove(int index) {
//        int[] temp = new int[arr.length - 1];
//        for(int i=0; i < temp.length; i++) {
//            if(i >= index) {
//                temp[i] = arr[i+1];
//            }
//            temp[i] = arr[i];
//        }
//        arr = temp;
//    } ~ by me
    public T remove() {
        T removed = (T) (arr[--size]);
        // casting require to cast the smaller type to bigger type
        return removed;
    }

    @Override
    public String toString() {
        return "CustomArrayList{" +
                "arr=" + Arrays.toString(arr) +
                ", size=" + size +
                '}';
    }

    public T get(int index) {
        return (T) arr[index];
    }
    public int size() {
        return size;
    }
    public void set(int index, int value) {
        arr[index] = value;
    }
    public static void main(String[] args) {

        CustomGenArrayList<Integer> cGenList = new CustomGenArrayList();

        cGenList.add(12);
        cGenList.add(12);
        cGenList.add(12);
        cGenList.add(12);
        cGenList.add(12);
        System.out.println(cGenList);

    }
}
