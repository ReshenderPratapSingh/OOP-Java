package packages.singleton;
import access.A;

public class Main {
    public static void main(String[] args) {
// Singleton obj = new Singleton(); // error: can't access private method
// so how are we going to creat an only object if we're not allowed to call the constructor
// by making an instance within class then defining getInstance() method within it, which will create an object only if the instance is empty (null)
// once found that instance has an object assigned to it, getInstance method will not create any new object and will return the same object to all other reference variables
        Singleton obj = Singleton.getInstance();
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();
        System.out.println(obj); //packages.singleton.Singleton@6acbcfc0
        System.out.println(obj1); //packages.singleton.Singleton@6acbcfc0
        System.out.println(obj2); // packages.singleton.Singleton@6acbcfc0
// so here all the reference variables are pointing to the same object

        // after access package was created
        A obj3 = new A(3, "rahul");
        System.out.println(obj3.getNum());
        obj3.setNum(5);
        System.out.println(obj3.getNum());

        // name is not public so you can't access it outside the package where its written w/o making it public first
//        System.out.println(obj3.name); // error

    }
}
