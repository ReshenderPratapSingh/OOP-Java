package generics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomArrayList {
    private int[] arr;
    private static int DEFAULT_SIZE = 10;
    private int size = 0;

    CustomArrayList() {
        this.arr = new int[DEFAULT_SIZE];
    }

    public void add(int num) {
        if(isFull()) {
            resize();
        }
        arr[size++] = num;
    }
    boolean isFull() {
        return arr.length == size;
    }
    private void resize() {
        int[] temp = new int[2 * arr.length];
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
    public int remove() {
        int removed = arr[--size];
        return removed;
    }

    @Override
    public String toString() {
        return "CustomArrayList{" +
                "arr=" + Arrays.toString(arr) +
                ", size=" + size +
                '}';
    }

    public int get(int index) {
        return arr[index];
    }
    public int size() {
        return size;
    }
    public void set(int index, int value) {
        arr[index] = value;
    }
    public static void main(String[] args) {
//        decalration of arraylist in this example
//        Raw use of parameterized class 'ArrayList'
        ArrayList list = new ArrayList();
        list.add(4);
        list.add(6);
        System.out.println(list.get(1));
        list.remove(1);
        list.add(7); // to get rid of error
        list.set(1, 8);
        list.size();
        System.out.println(list);

        CustomArrayList cList = new CustomArrayList();
        cList.add(1);
        cList.add(2);
        cList.add(3);
        cList.add(4);
        cList.add(5);

//        before overriden toString() method
        System.out.println(cList); // generics.CustomArrayList@7b23ec81

//        before overriden toString() method
        System.out.println(cList); // CustomArrayList{arr=[1, 2, 3, 4, 5, 0, 0, 0, 0, 0], size=5}

        System.out.println(cList.size());
//        here size 5 denotes the no. of elements added whereas the actual size of the list is 10

        for (int i = 0; i < 11; i++) {
            cList.add(i);
        }
        System.out.println(cList);

//        problem with our current arraylist is that it's of integer type : private int[] arr;

//        above code will throw an error because set doesn't create new position it only replaces that
//        to get rid of it add an element at 1st index and then you can reset it

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1); // works fine
//        list1.add("abc"); // throws an error: integer expected
//        what is this <Integer> here ? it's called generics it defines the type of data in the list1
//        the custom array list created by us only takes integer data types but now we'll create a custom array list that takes any data type

//        when this type isn't defined, the list accepts any type of data whether its int, double, string etc..
        ArrayList list2 = new ArrayList();
        list2.add(2);
        list2.add(2.1);
        list2.add("abc");
//        therefore a type has to be defined to ensure "type-safety"
        ArrayList<Integer> list3 = new ArrayList<>();
//        list3.add("abc"); throws an error
        list3.add(1); // works well
//        these types are classes Integer, String, Float... using primitives(int, float, double) will throw an error

    }
//    Internal working of arraylist
//    suppose we have an array list of size of 10, when we'll add the 11th element in it, it's size will get doubled
//    and old elements will be copied in this resized arraylist
//    after that this new element will be inserted
//    this process takes constant time on an average
//    amortised constant time complexity



}
