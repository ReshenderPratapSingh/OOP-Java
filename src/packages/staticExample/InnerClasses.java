package packages.staticExample;

public class InnerClasses {
//    static class Test1  {
//        // a non-static class can contain a static class
//        }

// when "Test" is kept inside InnerClasses with "static" =>  this is not dependent on the objects of InnerClasses
// when "Test" is kept inside InnerClasses without "static" =>  this is dependent on the objects of InnerClasses
static class Test {
    String name;

    public Test(String name) {
        this.name = name;
    }
    @Override
    public String toString(){
        return name ;
    }
//}
//} o/p : when this class is kept outside
// kunal
// rahul
    // que arise if "name" is a static then how could "name" have individual identities for obj a and obj b
    // BECAUSE: whenever we're talking about static context then we're talking about where it is mentioned as static
    // So, here Test is mentioned as static inside MyInnerClasses hence it is not dependent on the objects of MyInnerClasses
    // But, these two Test and main() can have instances of each other and depend on each other

    //since static classes / methods do not depend on objects and also objects are created during run time so they are resolved during compile time
    public static void main(String[] args) {
        Test a = new Test("kunal");
        Test b = new Test("rahul");

        System.out.println(a.name);
        System.out.println(b.name);
//       System.out.println(a); // o/p from built-in .toString() when a's class doesn't have one: packages.staticExample.MyInnerClasses$Test@6acbcfc0
        System.out.println(a); // o/p from .toString() of a's class: kunal
         }
}
//static class A {
//    // static class is not allowed here because its dependent on class which isn't present here
      // that is why it cannot exist w/o a class above it
//}

//class Test {
//    static String name;
//
//    public Test(String name) {
//        this.name = name;
//    }
//}
}
//o/p : when test class is kept outside and static is with "name" property then every object of this class will be named "kunal" because that is what is being passed at first call to its constructor
// and we know very well that smth with static remains independent of object
// rahul
// rahul