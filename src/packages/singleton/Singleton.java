package packages.singleton;

public class Singleton {
// if you only want to create only one object then you shouldn't allow anyone to call the constructor of this class
// so we can do this by private keyword before the constructor
    private Singleton() {

    }
    private static Singleton instance;
    public static Singleton getInstance() {
        // check if only one object is created on not
        if(instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
