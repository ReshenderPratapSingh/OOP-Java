package objectcloning.deepCopy;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Human kunal = new Human(12, "kunal");
        Human twin = (Human) kunal.clone();

        System.out.println("kunal: " + kunal);
        System.out.println("twin: " + twin);

        twin.arr[0] = 100;

        System.out.println("kunal: " + kunal);
        System.out.println("twin: " + twin);

        twin.name = "rahul";

        System.out.println("kunal: " + kunal);
        System.out.println("twin: " + twin);

//        12:58Great observation. String in Java is immutable — it can never be changed once created.
//        When you do twin.name = "rahul", you're not modifying the existing String object. You're just pointing twin.name to a new String "rahul". Kunal's name still points to the old "kunal" string.
//        But with the array, twin.arr[0] = 100 actually mutates the existing array object — which is why without deep copy, both kunal and twin would get affected.
//        That's the key difference — mutability.
//        https://claude.ai/share/8b416c37-7cc5-457d-b7de-77be9cf52c68
    }
}
