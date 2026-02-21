package properties.abstraction;

public class Main {
    public static void main(String[] args) {
        Box box = new Box();
        BoxWeight boxW = new BoxWeight();

        System.out.println(boxW.weight); // 8.9
//        System.out.println(boxW.l); // error: l is private
//        System.out.println(box.l); // error: l is private

        box.getL(); // 20
//        although 'l' is private but we are able to access it through a 'getL()' method which returns l
//        because they're in the same class and 'private' can only restrict smth to that class in which its written

//        DATA HIDING: the above way of making stuff 'private' & limiting its scope to the its class is called data hiding

        Son son = new Son(21);
        Daughter daughter = new Daughter(25);

        son.career("coder");
        daughter.career("doctor");

        son.partner("you know who" );
        daughter.partner("iron man");

//        Parent parent = new Parent();
//        System.out.println(parent.age);
//        abstract class cannot be instantiated
//        why? abstract clss cannot have an object because if we create an object of abstract class
//        and we call its method suppose career() it's not going to return us anything as its method doesn't have any body
//        hence its futile to create an object of abstract class

//        calling static method of abstract class
        Parent.greeting();

//        calling normal method of abstract class
        son.hello();

        Parent pc = new Son(12);
        System.out.println(pc.VALUE);
        System.out.println(pc.age);

    }
}
