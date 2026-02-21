package properties.polymorphism;

public class ObjectPrint {
    int num;

    public ObjectPrint(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "ObjectPrint { num = " + num + " }";
    }

    public static void main(String[] args) {
        ObjectPrint obj = new ObjectPrint(54);
        System.out.println(obj);

//        before an "overridden .toString() method"
//        o/p: properties.polymorphism.ObjectPrint@7b23ec81: this o/p is coming from .toString() of Object class

//        after "overridden toString() method"
//        o/p: ObjectPrint{ num = 54 }

//        now question arises that Shapes doesn't have any toString() method (if it extends to Shapes)
//        then why are you saying that toString() is overriding its super class
//        ans: every class in java extends to Object class
//        which has toString() method in it. its the same method that returned 'properties.polymorphism.ObjectPrint@7b23ec81'
//        but when i wrote a toString() method in ObjectPrint class which is a sub-class of Object class
//        this toString() method overrides the same method in the Object class and returns 'ObjectPrint { num = 54 }'

//        hover over toString() to read more
    }
}
