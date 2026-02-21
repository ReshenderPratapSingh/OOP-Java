package generics.comparision;

import java.util.ArrayList;
import java.util.function.Consumer;

public class LambdaFunctions {
//    lambda functions are in line functions (written in one line)
//    we use it when we don't need the name of the function

    public static void main(String[] args) {

    ArrayList<Integer> arr = new ArrayList<>();
    for(int i = 0; i < 5; i++) {
        arr.add(i + 1);
    }
//    arr.forEach((item) -> System.out.println(item * 2));

//    we can store it in Consumer type as well
    Consumer<Integer> fun = (item) -> System.out.println(item * 2);
    arr.forEach(fun);
//    we can assign it variables which are of type interfaces

    Operation sum = (a, b) -> a + b;
    Operation prod = (int a, int b) -> a * b;
    Operation sub = (int a, int b) -> a - b;
//    we're storing it an interface (Operation) because Consumer is an interface

    LambdaFunctions myCalculations = new LambdaFunctions();
        System.out.println(myCalculations.operate(1, 2, sum));
        System.out.println(myCalculations.operate(2, 3, sub));
        System.out.println(myCalculations.operate(4, 5, prod));

    }

    private int operate(int a, int b, Operation op) {
        return op.operation(a, b);
    }
    int sum(int a, int b) {
        return a + b;
    }
}
interface Operation {
    int operation(int a, int b);
}
