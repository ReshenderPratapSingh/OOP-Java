package access;

public class Main {
    public static void main(String[] args) {
        A obj = new A(2, "ramesh");
        System.out.println(obj.arr);

//        need to do few things
//        1. access the data members
//        2. modify the data members
//        data members are the properties in the A class

//        before private
//        1ex: sout(obj.num);
//        2ex: obj.num = 10;
//        from security pov allowing access to data members directly is not a good practice

//        after private
//        so we put keywords like private, public, protected before data members and prevent their direct access
//        now how we're going to access the data members with private keyword?
//        we do it via getter and setter methods

//        getter gets the value
        System.out.println(obj.getNum());
//        setter sets the value
        obj.setNum(10);
        // updated value
        System.out.println(obj.getNum());

//        when we make num public we're able to access it everywhere in the same package, some other package as well
//        when we do not specify anything (private and public) then we're able to access the prop in the same package w/o error
//        , but not in any other package

//        ex: name is neither public nor private
        System.out.println(obj.name); // ramesh



    }
}
