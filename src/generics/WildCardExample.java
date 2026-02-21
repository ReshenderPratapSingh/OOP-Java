package generics;

import java.util.Arrays;
import java.util.List;

public class WildCardExample <T extends Number> {
//    wild card means: what 'type' of elements you can provide
private Object[] arr;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    WildCardExample() {
        this.arr = new Object[DEFAULT_SIZE];
    }

    public void getList(List<Number> list) {
//        here we can only pass the 'Number' type list
//        we cannot pass subclasses of 'Number' here
//        📍but if you want to pass the subclasses of Number then do this -> (List <? extends Number> list)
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

        WildCardExample<Integer> cGenList = new WildCardExample();

        cGenList.add(12);
        cGenList.add(12);
        cGenList.add(12);
        cGenList.add(12);
        cGenList.add(12);
        System.out.println(cGenList);

//        WildCardExample<String> example = new WildCardExample();

//        throws an error, why? because its access to String type has been restricted
//        by writing <T extends to Number> in the generics
//        and Number class has no idea about String
//        so everytime we pass a type in custom array list it checks whether 'T' belongs to Number or Its sub-classes

    }
}
