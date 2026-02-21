package properties.polymorphism;

public class Numbers {
    int sum(int a, int b) {
        return a + b;
    }

//    doesn't make any difference
//    int sum(int b, int a) {
//        return a + b;
//    }

//    neeche arguments types ka order different hai isliye it works
    void concatinate(int n, String str) {
        System.out.println(n + str);
    }
    void concatinate(String str, int n) {
        System.out.println(n + str);
    }

    int sum(int a, int b, int c) {
        return a + b + c;
    }
    int sum(int a, int b, double c) {
        return (int)( a + b + c);
    }


    public static void main(String[] args) {
        Numbers num = new Numbers();
        num.concatinate(2, "two");
        num.concatinate("two", 3);
        System.out.println(num.sum(1, 2));
        System.out.println(num.sum(1, 2, 3));
        System.out.println(num.sum(1, 2, 3.0));
    }
}
