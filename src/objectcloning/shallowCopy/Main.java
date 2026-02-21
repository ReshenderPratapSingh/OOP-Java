package objectcloning.shallowCopy;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human kunal = new Human(35, "Kunal Kushuwaha");
        Human twin = (Human) kunal.clone();
        System.out.println(kunal);
//        o/p: {
//            age: 35
//            name: Kunal Kushuwaha
//            arr = [1, 2, 3, 4, 5]
//        }

        twin.age = 24; // primitive hence can only be changed for copied obj as it doesn't contain reference to original obj
        twin.arr[0] = 100; // non-primitive change will appear in both original and copied as non primitives hold reference of original obj fields

        System.out.println("original object : " + kunal);
//        original object : {
//            age: 35
//            name: Kunal Kushuwaha
//            arr = [100, 2, 3, 4, 5]
//        }

        System.out.println("copied object : " + twin);
//        copied object : {
//            age: 24
//            name: Kunal Kushuwaha
//            arr = [100, 2, 3, 4, 5]
//        }

//        this implies that when we copy any object into another object,
//        then primitives in the objects get copied as it is, but
//        the non-primitives are not copied instead they point to the reference of the original non-primities in the object being copied
//        that's why
//        when we change something in it then
//        the reference from where it was copied will also get changed
//        this is called "shallow copy"




    }
}
