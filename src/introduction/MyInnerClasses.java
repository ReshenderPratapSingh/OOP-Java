package introduction;

class MyTest {
    String name;
    MyTest(String name) {
        this.name = name;
    }
}
class MyTestI {
    static String name;
    MyTestI(String name) {
        MyTestI.name = name;
    }
}

public class MyInnerClasses {

    static class MyTestII {
        String name;
        MyTestII(String name) {
            this.name = name;
        }
    }
    static class MyTestIII {
        String name;
        MyTestIII(String name) {
            this.name = name;
        }
    }
    static class MyTestIV {
        String name;
        MyTestIV(String name) {
            this.name = name;
        }
        @Override
        public String toString() {
            return name;
        }
    }

    public static void main(String[] args) {
//      before using static with name prop for a class i.e, kept outside the MyInnerClasses (MyTest in this case)

        MyTest a = new MyTest("kunal");
        MyTest b = new MyTest("rahul");

        System.out.println("a.name: " + a.name); // a.name: kunal
        System.out.println("b.name: " + b.name); // b.name: rahul


//      after using static with name prop for a class i.e, kept outside the MyInnerClasses (MyTestI in this case)

        MyTestI c = new MyTestI("preeti");
        MyTestI d = new MyTestI("zinta");

        System.out.println("c.name: " + c.name); // c.name: zinta
        System.out.println("d.name: " + d.name); // d.name: zinta

//      why so?
//      the answer is static, using static before anything removes its dependency from its object
//      so, name became independent of the object in which its defined and shows the last updated value in it for all the objects of the MyTestI class
//      ⭐️both MyTest and MyTestI were kept outside the MyInnerClasses and both of them were non-static, and we were able to access them from the static context (psvm) w/o any error


//      look we can create a non-static class within MyInnerClasses but we won't be able to access it from static refernce(psvm) w/o turnin it into static, hence i've not written it because its useless as per my current knowledge
//      after using static with a class i.e, kept inside the MyInnerClasses (MyTestII in this case)

//      ⭐️MyTestII is kept inside the MyInnerClasses and when it was non-static it threw an error that a non-static class cannot be referenced from static context (psvm) hence we changed it to static
//      ⭐️but changing MyTestII to static doesn't resolve the complete error which occured while printing name prop, & it was the same error that non-static field cannot be referenced from a static context, so I've to put static before name as well
//      ⭐⭐️the above error occured because i wrote MyTestII.name = name which implied the i was trying to access the field(name) statically(via class name) and forced me to make the field(name) static to resolve the error
//      but the same error can be resolved by just accessing the field via object instance(this.name = name), and we did so there is no need to convert the field to static
//        https://claude.ai/share/83fea657-7a76-4cce-93c0-32e9717acc2e

        MyTestII e = new MyTestII("ram");
        MyTestII f = new MyTestII("krishn");

        System.out.println("e.name: " + e.name); // e.name: ram
        System.out.println("f.name: " + f.name); // f.name: krishn
//      why so?
//      the answer is static, using static before anything removes its dependency from its object
//      so, name became independent of the object in which its defined and shows the last updated value in it for all the objects of the MyTestI class


//      before @Override that is using built-in .toString()

        MyTestIII g = new MyTestIII("govind");

        System.out.println("g.name: " + g.name); // g.name: govind
        System.out.println(g); // introduction.MyInnerClasses$MyTestIII@723279cf


//      after @Override that is not using built-in .toString()

        MyTestIV h = new MyTestIV("radhe");

        System.out.println("h.name: " + h.name); // h.name: radhe
        System.out.println(h); // radhe


    }
}
