package introduction;

public class Main {
    public static void main(String[] args) {
//        Student student1;
//        System.out.println(student1); //before initialisation: object isn't initialised hence it throws error

        Student student1 = new Student();
        System.out.println(student1); //after initialisation: introduction.Student@6acbcfc0

        System.out.println(student1.rno); // before initialisation of prop: 0 (default value for int data type)
        System.out.println(student1.name); // before initialisation of prop: null (default value for String data type)
        System.out.println(student1.marks); // before initialisation of prop: 0.0 (default value for float data type)
        System.out.println(student1.pass); // before initialisation of prop: false (default value for boolean data type)

        System.out.println();

        student1.rno = 79;
        student1.name = "reshendra";
        student1.marks = 44.5f;
        student1.pass = true;

        System.out.println(student1.rno); //after initialisation of prop: 79
        System.out.println(student1.name); //after initialisation of prop: reshendra
        System.out.println(student1.marks); //after initialisation of prop: 45.5
        System.out.println(student1.pass); //after initialisation of prop: true

        System.out.println();
    }
}
class Student {
    int rno;
    String name;
    float marks;
    boolean pass;
}
