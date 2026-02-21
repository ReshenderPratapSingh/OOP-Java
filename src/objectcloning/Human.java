package objectcloning;

//  why are we adding 'implements Cloneable'?
//  because if we don't implement the Cloneable interface then clone() will throw "CloneNotSupportedException'
//  also because of this line jvm knows that we're to clone this class objects

public class Human implements Cloneable {
    int age;
    String name;

    Human(int age, String name) {
        this.age = age;
        this.name = name;
    }
    Human(Human other) {
        this.age = other.age;
        this.name = other.name;
    }
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
//   ⭐️ whatever we're using within a function if it throws some exception then we've to mention it in the function signature
    public String toString() {
        return "{" + "\n" +
                "   age : " + age + "\n" +
                "   name : " + name + "\n" +
                "}";
    }
//    question arises if this class doesn't have any abstract method then why are we implementing the Cloneable?
//    ans: its a way to tell jvm that we have to perform clone action on the object of Human type
//    so its just tellin the jvm that we're using clone on Human object
}